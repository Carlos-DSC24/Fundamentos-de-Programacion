Proceso Problema070
    Definir n, i, sig Como Entero;
    Definir pi_val Como Real;
    Escribir "Terminos: ";
    Leer n;
    pi_val <- 0;
    sig <- 1;
    Para i <- 1 Hasta n Hacer
        pi_val <- pi_val + sig * (4 / (2 * i - 1));
        sig <- sig * (-1);
    FinPara
    Escribir "Valor de PI: ", pi_val;
FinProceso
