#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>
#include <sys/types.h>
#include <sys/wait.h>

int main()
{
    pid_t pid = fork(); // 1. Clonación

    if (pid == -1)
    {
        perror("Error en fork");
        exit(1);
    }
    else if (pid == 0)
    {
        // 2. Proceso Hijo: sustituye su memoria por el programa 'ps'
        printf("Proceso hijo (PID: %d) ejecutando 'ps -e'\n", getpid());
        execlp("ps", "ps", "-e", NULL);
        perror("Error en execlp"); // Solo se ejecuta si falla exec
        exit(1);
    }
    else
    {
        // 3. Proceso Padre: espera al hijo
        wait(NULL);
        printf("El proceso hijo ha terminado.\n");
    }
    return 0;
}
