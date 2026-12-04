Proceso Problema080
    Definir i, c Como Entero;
    Definir p Como Real;
    Dimension a[5];
    c <- 0;
    Para i <- 0 Hasta 4 Hacer
        Escribir "Numero ", i + 1, ": ";
        Leer a[i];
        Si a[i] > 0 Entonces
            c <- c + 1;
        FinSi
    FinPara
    p <- (c * 100) / 5;
    Escribir "Porcentaje positivos: ", p, "%";
FinProceso
