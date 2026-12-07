/* Concurso de preguntas con procesos y tuberías
 * Compilar: gcc -Wall -Wextra -o concurso concurso.c
 * Ejecutar: ./concurso preguntas.txt */
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <strings.h>
#include <time.h>
#include <unistd.h>
#include <sys/wait.h>

#define MAX 200 /* máximo de preguntas */
#define TP 256  /* tamaño del mensaje de pregunta (padre -> hijo) */
#define TR 64   /* tamaño del mensaje de respuesta (hijo -> padre) */

char preguntas[MAX][TP], respuestas[MAX][TR];
int total = 0;

/* Pide un número entre 1 y max (fgets + sscanf para no dejar "\n" en el búfer) */
int pedir_numero(const char *texto, int max)
{
    char linea[64];
    int n;
    while (1)
    {
        printf("%s", texto);
        fflush(stdout);
        if (fgets(linea, sizeof(linea), stdin) == NULL)
            exit(EXIT_FAILURE);
        if (sscanf(linea, "%d", &n) == 1 && n >= 1 && n <= max)
            return n;
        printf("Valor no válido (1-%d)\n", max);
    }
}

/* Lee el fichero: línea impar = pregunta, línea par = respuesta */
void cargar_preguntas(const char *nombre)
{
    FILE *f = fopen(nombre, "r");
    if (f == NULL)
    {
        perror("fopen");
        exit(EXIT_FAILURE);
    }

    while (total < MAX && fgets(preguntas[total], TP, f) != NULL)
    {
        if (fgets(respuestas[total], TR, f) == NULL)
        {
            fprintf(stderr, "El fichero tiene un número impar de líneas\n");
            exit(EXIT_FAILURE);
        }
        preguntas[total][strcspn(preguntas[total], "\r\n")] = '\0';
        respuestas[total][strcspn(respuestas[total], "\r\n")] = '\0';
        if (respuestas[total][0] == '\0' || strchr(respuestas[total], ' ') != NULL)
        {
            fprintf(stderr, "La respuesta de la pregunta %d no es una única palabra\n", total + 1);
            exit(EXIT_FAILURE);
        }
        total++;
    }
    fclose(f);
    if (total == 0)
    {
        fprintf(stderr, "El fichero está vacío\n");
        exit(EXIT_FAILURE);
    }
}

/* Código del hijo (jugador): lee preguntas, pide la respuesta y la devuelve */
void codigo_jugador(int num, int pipe_padre_hijo[2], int pipe_hijo_padre[2])
{
    char pregunta[TP], respuesta[TR], linea[256];

    close(pipe_padre_hijo[1]); /* no escribe en la tubería 1 */
    close(pipe_hijo_padre[0]); /* no lee de la tubería 2 */
    printf("\n=== Turno del jugador %d (PID %d) ===\n", num, getpid());

    /* read() devuelve 0 cuando el padre cierra su extremo de escritura (EOF) */
    while (read(pipe_padre_hijo[0], pregunta, TP) > 0)
    {
        printf("[Jugador %d | PID %d] %s\n> ", num, getpid(), pregunta);
        fflush(stdout);
        memset(respuesta, 0, TR);
        if (fgets(linea, sizeof(linea), stdin) != NULL)
            sscanf(linea, "%63s", respuesta);
        if (write(pipe_hijo_padre[1], respuesta, TR) == -1)
        {
            perror("write");
            exit(EXIT_FAILURE);
        }
    }
    close(pipe_padre_hijo[0]);
    close(pipe_hijo_padre[1]);
    exit(0);
}

/* Turno de un jugador (padre): devuelve los aciertos */
int jugar_turno(int num, int k, int *pid_hijo)
{
    int pipe_padre_hijo[2], pipe_hijo_padre[2];
    int orden[MAX], aciertos = 0, status;
    char respuesta[TR];

    if (pipe(pipe_padre_hijo) == -1 || pipe(pipe_hijo_padre) == -1)
    {
        perror("pipe");
        exit(EXIT_FAILURE);
    }
    fflush(stdout);
    pid_t pid = fork();
    if (pid < 0)
    {
        perror("fork");
        exit(EXIT_FAILURE);
    }
    if (pid == 0)
        codigo_jugador(num, pipe_padre_hijo, pipe_hijo_padre); /* HIJO */

    /* PADRE */
    *pid_hijo = pid;
    close(pipe_padre_hijo[0]); /* no lee de la tubería 1 */
    close(pipe_hijo_padre[1]); /* no escribe en la tubería 2 */

    for (int i = 0; i < total; i++)
        orden[i] = i;
    for (int i = 0; i < k; i++)
    {
        /* elegimos al azar entre las preguntas que quedan (sin repetir) */
        int r = i + rand() % (total - i), temp = orden[i];
        orden[i] = orden[r];
        orden[r] = temp;
        int q = orden[i];

        if (write(pipe_padre_hijo[1], preguntas[q], TP) == -1)
        {
            perror("write");
            break;
        }
        if (read(pipe_hijo_padre[0], respuesta, TR) <= 0)
        {
            fprintf(stderr, "Sin respuesta\n");
            break;
        }

        if (strcasecmp(respuesta, respuestas[q]) == 0)
        {
            aciertos++;
            printf("  -> Correcto\n");
        }
        else
        {
            printf("  -> Incorrecto (era: %s)\n", respuestas[q]);
        }
    }

    close(pipe_padre_hijo[1]); /* provoca EOF en el hijo */
    close(pipe_hijo_padre[0]);
    if (waitpid(pid, &status, 0) == -1)
        perror("waitpid");
    else if (!WIFEXITED(status) || WEXITSTATUS(status) != 0)
        fprintf(stderr, "El hijo %d terminó mal\n", num);
    return aciertos;
}

int main(int argc, char *argv[])
{
    cargar_preguntas(argc > 1 ? argv[1] : "preguntas.txt");
    setvbuf(stdin, NULL, _IONBF, 0); /* stdin compartido con los hijos */
    srand(time(NULL));

    char texto[64];
    int n = pedir_numero("Número de jugadores: ", 1000);
    snprintf(texto, sizeof(texto), "Preguntas por jugador (1-%d): ", total);
    int k = pedir_numero(texto, total);

    int aciertos[n], pids[n], max = 0;
    for (int i = 0; i < n; i++)
        aciertos[i] = jugar_turno(i + 1, k, &pids[i]); /* turnos secuenciales */

    printf("\n===== CLASIFICACIÓN FINAL =====\n");
    for (int i = 0; i < n; i++)
    {
        printf("Jugador %d (PID %d): %d/%d (%.1f%%)\n", i + 1, pids[i], aciertos[i], k, 100.0 * aciertos[i] / k);
        if (aciertos[i] > max)
            max = aciertos[i];
    }
    printf("Ganador/es:");
    for (int i = 0; i < n; i++)
        if (aciertos[i] == max)
            printf(" Jugador %d", i + 1);
    printf(" (%d aciertos)\n", max);
    return 0;
}
