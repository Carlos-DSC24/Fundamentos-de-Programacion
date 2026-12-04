Proceso Problema060
    Definir n1, n2, i, s1, s2 Como Entero;
    Definir r Como Caracter;
    Escribir "Numero 1: ";
    Leer n1;
    Escribir "Numero 2: ";
    Leer n2;
    s1 <- 0;
    Para i <- 1 Hasta trunc(n1 / 2) Hacer
        Si n1 mod i = 0 Entonces
            s1 <- s1 + i;
        FinSi
    FinPara
    s2 <- 0;
    Para i <- 1 Hasta trunc(n2 / 2) Hacer
        Si n2 mod i = 0 Entonces
            s2 <- s2 + i;
        FinSi
    FinPara
    Si n1 = s2 Y n2 = s1 Entonces
        r <- "SON AMIGOS";
    SiNo
        r <- "NO SON AMIGOS";
    FinSi
    Escribir "Resultado: ", r;
FinProceso
