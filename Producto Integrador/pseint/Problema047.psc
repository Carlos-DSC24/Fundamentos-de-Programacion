Proceso Problema047
    Definir n, t, d, ni Como Entero;
    Definir r Como Caracter;
    Escribir "Numero: ";
    Leer n;
    t <- n;
    ni <- 0;
    Mientras t > 0 Hacer
        d <- t mod 10;
        ni <- (ni * 10) + d;
        t <- trunc(t / 10);
    FinMientras
    Si n = ni Entonces
        r <- "ES CAPICUA";
    SiNo
        r <- "NO ES CAPICUA";
    FinSi
    Escribir "Resultado: ", r;
FinProceso
