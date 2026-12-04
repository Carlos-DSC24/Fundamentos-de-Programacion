Proceso Problema088
    Definir f, c, sc Como Entero;
    Dimension m[2, 3];
    Para f <- 0 Hasta 1 Hacer
        Para c <- 0 Hasta 2 Hacer
            Escribir "M[", f, ",", c, "]: ";
            Leer m[f, c];
        FinPara
    FinPara
    Para c <- 0 Hasta 2 Hacer
        sc <- 0;
        Para f <- 0 Hasta 1 Hacer
            sc <- sc + m[f, c];
        FinPara
        Escribir "Suma columna ", c, ": ", sc;
    FinPara
FinProceso
