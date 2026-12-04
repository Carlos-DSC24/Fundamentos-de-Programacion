Proceso Problema085
    Definir f, c Como Entero;
    Dimension a[2, 2], b[2, 2], s[2, 2];
    Para f <- 0 Hasta 1 Hacer
        Para c <- 0 Hasta 1 Hacer
            Escribir "A[", f, ",", c, "]: ";
            Leer a[f, c];
        FinPara
    FinPara
    Para f <- 0 Hasta 1 Hacer
        Para c <- 0 Hasta 1 Hacer
            Escribir "B[", f, ",", c, "]: ";
            Leer b[f, c];
            s[f, c] <- a[f, c] + b[f, c];
        FinPara
    FinPara
    Escribir "Matriz suma:";
    Para f <- 0 Hasta 1 Hacer
        Para c <- 0 Hasta 1 Hacer
            Escribir Sin Saltar s[f, c], " ";
        FinPara
        Escribir "";
    FinPara
FinProceso
