Proceso Problema042
    Definir ni, nf, i, cp, cn Como Entero;
    Escribir "Numero inicial: ";
    Leer ni;
    Escribir "Numero final: ";
    Leer nf;
    cp <- 0;
    cn <- 0;
    i <- ni;
    Mientras i <= nf Hacer
        Si i > 0 Entonces
            cp <- cp + 1;
        SiNo
            Si i < 0 Entonces
                cn <- cn + 1;
            FinSi
        FinSi
        i <- i + 1;
    FinMientras
    Escribir "Cantidad positivos: ", cp;
    Escribir "Cantidad negativos: ", cn;
FinProceso
