Proceso Problema044
    Definir n, c, d Como Entero;
    Escribir "Numero: ";
    Leer n;
    c <- 0;
    Mientras n > 0 Hacer
        d <- n mod 10;
        Si d mod 2 = 0 Entonces
            c <- c + 1;
        FinSi
        n <- trunc(n / 10);
    FinMientras
    Escribir "Cantidad digitos pares: ", c;
FinProceso
