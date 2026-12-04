Proceso Problema063
    Definir n, i, c Como Entero;
    Escribir "Numero: ";
    Leer n;
    c <- 0;
    Para i <- 1 Hasta n Hacer
        Si n mod i = 0 Entonces
            c <- c + 1;
        FinSi
    FinPara
    Escribir "Cantidad divisores: ", c;
FinProceso
