Proceso Problema043
    Definir ni, nf, i, c Como Entero;
    Escribir "Numero inicial: ";
    Leer ni;
    Escribir "Numero final: ";
    Leer nf;
    c <- 0;
    i <- ni;
    Mientras i <= nf Hacer
        Si i mod 5 = 0 Entonces
            c <- c + 1;
        FinSi
        i <- i + 1;
    FinMientras
    Escribir "Cantidad: ", c;
FinProceso
