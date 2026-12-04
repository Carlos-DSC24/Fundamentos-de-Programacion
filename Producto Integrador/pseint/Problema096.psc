SubProceso r <- Sumar(a, b)
    Definir r Como Entero;
    r <- a + b;
FinSubProceso

Proceso Problema096
    Definir n1, n2 Como Entero;
    Escribir "Numero 1: ";
    Leer n1;
    Escribir "Numero 2: ";
    Leer n2;
    Escribir "Suma: ", Sumar(n1, n2);
FinProceso
