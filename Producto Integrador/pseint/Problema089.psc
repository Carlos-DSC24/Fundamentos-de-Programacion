Proceso Problema089
    Definir f, c, k Como Entero;
    Dimension a[2, 2], b[2, 2], p[2, 2];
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
        FinPara
    FinPara
    Para f <- 0 Hasta 1 Hacer
        Para c <- 0 Hasta 1 Hacer
            p[f, c] <- 0;
            Para k <- 0 Hasta 1 Hacer
                p[f, c] <- p[f, c] + a[f, k] * b[k, c];
            FinPara
        FinPara
    FinPara
    Escribir "Matriz producto:";
    Para f <- 0 Hasta 1 Hacer
        Para c <- 0 Hasta 1 Hacer
            Escribir Sin Saltar p[f, c], " ";
        FinPara
        Escribir "";
    FinPara
FinProceso
