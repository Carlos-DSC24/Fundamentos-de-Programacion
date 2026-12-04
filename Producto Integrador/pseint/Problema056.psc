Proceso Problema056
    Definir n1, n2, c Como Entero;
    Escribir "Numero 1: ";
    Leer n1;
    Escribir "Numero 2: ";
    Leer n2;
    c <- 0;
    Mientras n1 >= n2 Hacer
        n1 <- n1 - n2;
        c <- c + 1;
    FinMientras
    Escribir "Cociente: ", c;
    Escribir "Residuo: ", n1;
FinProceso
