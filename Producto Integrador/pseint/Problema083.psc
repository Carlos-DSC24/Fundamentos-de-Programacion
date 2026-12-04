Proceso Problema083
    Definir f, c, may Como Entero;
    Dimension m[2, 2];
    Para f <- 0 Hasta 1 Hacer
        Para c <- 0 Hasta 1 Hacer
            Escribir "Elemento [", f, ",", c, "]: ";
            Leer m[f, c];
        FinPara
    FinPara
    may <- m[0, 0];
    Para f <- 0 Hasta 1 Hacer
        Para c <- 0 Hasta 1 Hacer
            Si m[f, c] > may Entonces
                may <- m[f, c];
            FinSi
        FinPara
    FinPara
    Escribir "Mayor: ", may;
FinProceso
