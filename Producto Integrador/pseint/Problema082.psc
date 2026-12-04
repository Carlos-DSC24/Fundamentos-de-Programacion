Proceso Problema082
    Definir f, c, s Como Entero;
    Dimension m[2, 2];
    s <- 0;
    Para f <- 0 Hasta 1 Hacer
        Para c <- 0 Hasta 1 Hacer
            Escribir "Elemento [", f, ",", c, "]: ";
            Leer m[f, c];
            s <- s + m[f, c];
        FinPara
    FinPara
    Escribir "Suma matriz: ", s;
FinProceso
