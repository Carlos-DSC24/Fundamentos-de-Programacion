Proceso Problema050
    Definir n, b, d, n10, p Como Entero;
    Escribir "Numero: ";
    Leer n;
    Escribir "Base origen: ";
    Leer b;
    n10 <- 0;
    p <- 1;
    Mientras n > 0 Hacer
        d <- n mod 10;
        n10 <- n10 + d * p;
        p <- p * b;
        n <- trunc(n / 10);
    FinMientras
    Escribir "Numero base 10: ", n10;
FinProceso
