Proceso Problema057
    Definir n, c Como Entero;
    Escribir "Numero: ";
    Leer n;
    c <- 0;
    Repetir
        n <- trunc(n / 10);
        c <- c + 1;
    Hasta Que n = 0
    Escribir "Cantidad de cifras: ", c;
FinProceso
