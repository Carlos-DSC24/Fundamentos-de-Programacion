Proceso Problema046
    Definir n, d, ni Como Entero;
    Escribir "Numero: ";
    Leer n;
    ni <- 0;
    Mientras n > 0 Hacer
        d <- n mod 10;
        ni <- (ni * 10) + d;
        n <- trunc(n / 10);
    FinMientras
    Escribir "Inverso: ", ni;
FinProceso
