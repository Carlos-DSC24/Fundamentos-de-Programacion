Proceso Problema053
    Definir i, ni, nf, c Como Entero;
    Escribir "Numero inicial: ";
    Leer ni;
    Escribir "Numero final: ";
    Leer nf;
    c <- 0;
    Para i <- ni Hasta nf Hacer
        Si i mod 5 = 0 Entonces
            c <- c + 1;
        FinSi
    FinPara
    Escribir "Cantidad: ", c;
FinProceso
