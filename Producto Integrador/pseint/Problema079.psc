Proceso Problema079
    Definir i, s Como Entero;
    Definir p Como Real;
    Dimension a[5];
    s <- 0;
    Para i <- 0 Hasta 4 Hacer
        Escribir "Numero ", i + 1, ": ";
        Leer a[i];
        s <- s + a[i];
    FinPara
    p <- s / 5;
    Escribir "Promedio: ", p;
FinProceso
