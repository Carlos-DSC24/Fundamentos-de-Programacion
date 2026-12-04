Proceso Problema045
    Definir n, d, m Como Entero;
    Escribir "Numero: ";
    Leer n;
    m <- 0;
    Mientras n > 0 Hacer
        d <- n mod 10;
        Si d > m Entonces
            m <- d;
        FinSi
        n <- trunc(n / 10);
    FinMientras
    Escribir "Digito mayor: ", m;
FinProceso
