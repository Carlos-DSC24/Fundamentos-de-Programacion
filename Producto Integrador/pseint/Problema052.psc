Proceso Problema052
    Definir i, ni, nf, cp, cn Como Entero;
    Escribir "Numero inicial: ";
    Leer ni;
    Escribir "Numero final: ";
    Leer nf;
    cp <- 0;
    cn <- 0;
    Para i <- ni Hasta nf Hacer
        Si i > 0 Entonces
            cp <- cp + 1;
        SiNo
            Si i < 0 Entonces
                cn <- cn + 1;
            FinSi
        FinSi
    FinPara
    Escribir "Cantidad positivos: ", cp;
    Escribir "Cantidad negativos: ", cn;
FinProceso
