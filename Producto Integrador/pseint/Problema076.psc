Proceso Problema076
    Definir i, b, pos Como Entero;
    Dimension a[5];
    Para i <- 0 Hasta 4 Hacer
        Escribir "Numero ", i + 1, ": ";
        Leer a[i];
    FinPara
    Escribir "Numero a buscar: ";
    Leer b;
    pos <- -1;
    Para i <- 0 Hasta 4 Hacer
        Si a[i] = b Y pos = -1 Entonces
            pos <- i;
        FinSi
    FinPara
    Si pos <> -1 Entonces
        Escribir "Encontrado en posicion: ", pos;
    SiNo
        Escribir "No encontrado";
    FinSi
FinProceso
