Proceso Problema075
    Definir i, cp, ci Como Entero;
    Dimension a[5];
    cp <- 0;
    ci <- 0;
    Para i <- 0 Hasta 4 Hacer
        Escribir "Numero ", i + 1, ": ";
        Leer a[i];
        Si a[i] mod 2 = 0 Entonces
            cp <- cp + 1;
        SiNo
            ci <- ci + 1;
        FinSi
    FinPara
    Escribir "Pares: ", cp;
    Escribir "Impares: ", ci;
FinProceso
