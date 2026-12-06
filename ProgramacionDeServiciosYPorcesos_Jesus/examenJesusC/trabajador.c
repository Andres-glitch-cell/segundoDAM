#include <stdio.h>
#include <stdlib.h>
#include <pthread.h>
#include <unistd.h>
#include <fcntl.h>

// Prototipos de funciones
void *Trabajador_A(void *arg);
void *Trabajador_B(void *arg);
void comunicarMaestroConTrabajador(void);

int main()
{
    pthread_t hiloTrabajadorA, hiloTrabajadorB;

    // Crear y iniciar el hilo para worker_a
    if (pthread_create(&hiloTrabajadorA, NULL, Trabajador_A, NULL) != 0)
    {
        perror("pthread_create");
        exit(EXIT_FAILURE);
    }

    // Crear y iniciar el hilo para worker_b
    if (pthread_create(&hiloTrabajadorB, NULL, Trabajador_B, NULL) != 0)
    {
        perror("pthread_create");
        exit(EXIT_FAILURE);
    }

    // Esperar que los hilos terminen
    pthread_join(hiloTrabajadorA, NULL);
    pthread_join(hiloTrabajadorB, NULL);

    printf("Ambos hilos han terminado.\n");

    return 0;
}

// Función para el hilo trabajador A
void *Trabajador_A(void *arg)
{
    printf("Hilo A iniciado. Iniciando filtrado de errores criticos...\n");
    sleep(2); // Simulación de trabajo
    printf("Filtrado de errores criticos completado.\n");

    return NULL;
}

// Función para el hilo trabajador B
void *Trabajador_B(void *arg)
{
    printf("Hilo B iniciado. Iniciando procesamiento de otras tareas...\n");
    sleep(2); // Simulación de trabajo
    printf("Procesamiento de otras tareas completado.\n");
}

// Función para comunicar el maestro con trabajador A
void comunicarMaestroConTrabajador()
{
    char buffer[100];
    ssize_t bytes_read, bytes_written;

    // Abrir el pipe para escritura
    int fd_write = open("maestro_trabajador_A_pipe", O_WRONLY);
    if (fd_write == -1)
    {
        perror("open");
        return;
    }

    // Escribir la longitud del buffer
    bytes_written = write(fd_write, (const char *)&bytes_written, sizeof(bytes_written));
    if (bytes_written != sizeof(bytes_written))
    {
        perror("write");
    }

    // Escribir el lote inicial
    snprintf(buffer, sizeof(buffer), "Lote de logs\n");
    bytes_written = write(fd_write, buffer, strlen(buffer));
    if (bytes_written != strlen(buffer))
    {
        perror("write");
    }

    close(fd_write);

    printf("Lote de logs enviado al hilo A.\n");
}
