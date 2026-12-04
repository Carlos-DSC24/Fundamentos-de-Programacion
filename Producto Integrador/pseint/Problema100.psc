SubProceso r <- PotenciaRec(b, e)
    Definir r Como Entero;
    Si e = 0 Entonces
        r <- 1;
    SiNo
        r <- b * PotenciaRec(b, e - 1);
    FinSi
FinSubProceso

Proceso Problema100
    Definir b, e Como Entero;
    Escribir "Base: ";
    Leer b;
    Escribir "Exponente: ";
    Leer e;
    Escribir "Potencia: ", PotenciaRec(b, e);
FinProceso
