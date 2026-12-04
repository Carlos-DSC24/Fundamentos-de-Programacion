Proceso Problema087
    Definir f, c, sf Como Entero;
    Dimension m[2, 3];
    Para f <- 0 Hasta 1 Hacer
        Para c <- 0 Hasta 2 Hacer
            Escribir "M[", f, ",", c, "]: ";
            Leer m[f, c];
        FinPara
    FinPara
    Para f <- 0 Hasta 1 Hacer
        sf <- 0;
        Para c <- 0 Hasta 2 Hacer
            sf <- sf + m[f, c];
        FinPara
        Escribir "Suma fila ", f, ": ", sf;
    FinPara
FinProceso
