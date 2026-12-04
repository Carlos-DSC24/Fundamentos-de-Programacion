Proceso Problema077
    Definir i, j, aux Como Entero;
    Dimension a[5];
    Para i <- 0 Hasta 4 Hacer
        Escribir "Numero ", i + 1, ": ";
        Leer a[i];
    FinPara
    Para i <- 0 Hasta 3 Hacer
        Para j <- 0 Hasta 3 - i Hacer
            Si a[j] > a[j + 1] Entonces
                aux <- a[j];
                a[j] <- a[j + 1];
                a[j + 1] <- aux;
            FinSi
        FinPara
    FinPara
    Escribir "Arreglo ordenado:";
    Para i <- 0 Hasta 4 Hacer
        Escribir a[i];
    FinPara
FinProceso
