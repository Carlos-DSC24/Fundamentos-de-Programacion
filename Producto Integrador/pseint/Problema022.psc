Proceso Problema022
    Definir DG, DA, RG, RA, mc, m, tp Como Real;
    Definir tc, fp Como Caracter;
    DG <- 0.15; DA <- 0.2; RG <- 0.1; RA <- 0.05;
    Escribir "Monto de compra: ";
    Leer mc;
    Escribir "Tipo de cliente (G/A): ";
    Leer tc;
    Escribir "Forma de pago (C/P): ";
    Leer fp;
    Si tc = "G" Entonces
        Si fp = "C" Entonces
            m <- mc * DG;
            tp <- mc - m;
            Escribir "Descuento 15%: ", m;
        SiNo
            m <- mc * RG;
            tp <- mc + m;
            Escribir "Recargo 10%: ", m;
        FinSi
    SiNo
        Si fp = "C" Entonces
            m <- mc * DA;
            tp <- mc - m;
            Escribir "Descuento 20%: ", m;
        SiNo
            m <- mc * RA;
            tp <- mc + m;
            Escribir "Recargo 5%: ", m;
        FinSi
    FinSi
    Escribir "Total a pagar: ", tp;
FinProceso
