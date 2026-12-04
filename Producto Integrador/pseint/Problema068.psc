Proceso Problema068
    Definir n, i, a, b, c, s Como Entero;
    Escribir "Cantidad de terminos: ";
    Leer n;
    a <- 0;
    b <- 1;
    s <- 0;
    Para i <- 1 Hasta n Hacer
        s <- s + a;
        c <- a + b;
        a <- b;
        b <- c;
    FinPara
    Escribir "Suma Fibonacci: ", s;
FinProceso
