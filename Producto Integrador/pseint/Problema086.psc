Proceso Problema086
    Definir f, c Como Entero;
    Dimension m[2, 3], t[3, 2];
    Para f <- 0 Hasta 1 Hacer
        Para c <- 0 Hasta 2 Hacer
            Escribir "M[", f, ",", c, "]: ";
            Leer m[f, c];
            t[c, f] <- m[f, c];
        FinPara
    FinPara
    Escribir "Matriz transpuesta:";
    Para f <- 0 Hasta 2 Hacer
        Para c <- 0 Hasta 1 Hacer
            Escribir Sin Saltar t[f, c], " ";
        FinPara
        Escribir "";
    FinPara
FinProceso
