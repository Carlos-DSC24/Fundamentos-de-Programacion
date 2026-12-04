Proceso Problema065
    Definir n1, n2, mcd, r Como Entero;
    Escribir "Numero 1: ";
    Leer n1;
    Escribir "Numero 2: ";
    Leer n2;
    Mientras n2 <> 0 Hacer
        r <- n1 mod n2;
        n1 <- n2;
        n2 <- r;
    FinMientras
    mcd <- n1;
    Escribir "MCD: ", mcd;
FinProceso
