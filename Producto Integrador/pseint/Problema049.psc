Proceso Problema049
    Definir n, d, b, p Como Entero;
    Definir r Como Caracter;
    Escribir "Numero: ";
    Leer n;
    Escribir "Base: ";
    Leer b;
    r <- "SI PERTENECE";
    Mientras n > 0 Hacer
        d <- n mod 10;
        Si d >= b Entonces
            r <- "NO PERTENECE";
        FinSi
        n <- trunc(n / 10);
    FinMientras
    Escribir "Resultado: ", r;
FinProceso
