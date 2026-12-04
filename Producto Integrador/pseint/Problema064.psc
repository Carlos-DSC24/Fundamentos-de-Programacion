Proceso Problema064
    Definir n, i, s Como Entero;
    Definir r Como Caracter;
    Escribir "Numero: ";
    Leer n;
    s <- 0;
    Para i <- 1 Hasta trunc(n / 2) Hacer
        Si n mod i = 0 Entonces
            s <- s + i;
        FinSi
    FinPara
    Si n = s Y n > 0 Entonces
        r <- "ES PERFECTO";
    SiNo
        r <- "NO ES PERFECTO";
    FinSi
    Escribir "Resultado: ", r;
FinProceso
