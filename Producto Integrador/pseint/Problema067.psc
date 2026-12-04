Proceso Problema067
    Definir n, i, a, b, c Como Entero;
    Escribir "Cantidad de terminos: ";
    Leer n;
    a <- 0;
    b <- 1;
    Para i <- 1 Hasta n Hacer
        Escribir a;
        c <- a + b;
        a <- b;
        b <- c;
    FinPara
FinProceso
