Proceso Problema069
    Definir n, i, f Como Entero;
    Definir e Como Real;
    Escribir "Terminos: ";
    Leer n;
    e <- 1;
    f <- 1;
    Para i <- 1 Hasta n Hacer
        f <- f * i;
        e <- e + (1 / f);
    FinPara
    Escribir "Valor de e: ", e;
FinProceso
