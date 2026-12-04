Proceso Problema066
    Definir n1, n2, a, b, r, mcm Como Entero;
    Escribir "Numero 1: ";
    Leer n1;
    Escribir "Numero 2: ";
    Leer n2;
    a <- n1;
    b <- n2;
    Mientras b <> 0 Hacer
        r <- a mod b;
        a <- b;
        b <- r;
    FinMientras
    mcm <- trunc((n1 * n2) / a);
    Escribir "MCM: ", mcm;
FinProceso
