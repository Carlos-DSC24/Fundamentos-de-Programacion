SubProceso r <- MayorDeDos(a, b)
    Definir r Como Entero;
    Si a > b Entonces
        r <- a;
    SiNo
        r <- b;
    FinSi
FinSubProceso

Proceso Problema097
    Definir n1, n2 Como Entero;
    Escribir "Numero 1: ";
    Leer n1;
    Escribir "Numero 2: ";
    Leer n2;
    Escribir "Mayor: ", MayorDeDos(n1, n2);
FinProceso
