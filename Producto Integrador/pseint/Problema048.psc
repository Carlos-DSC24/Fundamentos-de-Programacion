Proceso Problema048
    Definir n, b, d, nb, p Como Entero;
    Escribir "Numero base 10: ";
    Leer n;
    Escribir "Base destino: ";
    Leer b;
    nb <- 0;
    p <- 1;
    Mientras n > 0 Hacer
        d <- n mod b;
        nb <- nb + d * p;
        p <- p * 10;
        n <- trunc(n / b);
    FinMientras
    Escribir "Numero convertido: ", nb;
FinProceso
