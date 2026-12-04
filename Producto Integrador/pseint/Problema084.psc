Proceso Problema084
    Definir f, c, s Como Entero;
    Dimension m[3, 3];
    Para f <- 0 Hasta 2 Hacer
        Para c <- 0 Hasta 2 Hacer
            Escribir "Elemento [", f, ",", c, "]: ";
            Leer m[f, c];
        FinPara
    FinPara
    s <- 0;
    Para f <- 0 Hasta 2 Hacer
        s <- s + m[f, f];
    FinPara
    Escribir "Suma diagonal principal: ", s;
FinProceso
