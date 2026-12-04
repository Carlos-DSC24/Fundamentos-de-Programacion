Proceso Problema024
    Definir a, b, c, d, x1, x2 Como Real;
    Escribir "a: ";
    Leer a;
    Escribir "b: ";
    Leer b;
    Escribir "c: ";
    Leer c;
    d <- (b ^ 2) - 4 * a * c;
    Si a <> 0 Y d >= 0 Entonces
        x1 <- (-b + rc(d)) / (2 * a);
        x2 <- (-b - rc(d)) / (2 * a);
    SiNo
        x1 <- 0;
        x2 <- 0;
    FinSi
    Escribir "x1: ", x1;
    Escribir "x2: ", x2;
FinProceso
