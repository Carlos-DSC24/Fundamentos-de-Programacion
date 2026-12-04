Proceso Problema058
    Definir n, i Como Entero;
    Definir flag Como Logico;
    Definir r Como Caracter;
    Escribir "Numero: ";
    Leer n;
    flag <- Verdadero;
    Si n <= 1 Entonces
        flag <- Falso;
    SiNo
        Para i <- 2 Hasta trunc(n / 2) Hacer
            Si n mod i = 0 Entonces
                flag <- Falso;
            FinSi
        FinPara
    FinSi
    Si flag Entonces
        r <- "ES PRIMO";
    SiNo
        r <- "NO ES PRIMO";
    FinSi
    Escribir "Resultado: ", r;
FinProceso
