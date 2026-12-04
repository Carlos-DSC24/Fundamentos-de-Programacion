Proceso Problema073
    Definir i, m Como Entero;
    Dimension a[5];
    Para i <- 0 Hasta 4 Hacer
        Escribir "Numero ", i + 1, ": ";
        Leer a[i];
    FinPara
    m <- a[0];
    Para i <- 1 Hasta 4 Hacer
        Si a[i] > m Entonces
            m <- a[i];
        FinSi
    FinPara
    Escribir "Mayor: ", m;
FinProceso
