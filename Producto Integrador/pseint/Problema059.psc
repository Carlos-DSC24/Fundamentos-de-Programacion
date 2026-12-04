Proceso Problema059
    Definir n, i, j, c Como Entero;
    Definir flag Como Logico;
    Escribir "Numero: ";
    Leer n;
    c <- 0;
    Para i <- 2 Hasta n Hacer
        flag <- Verdadero;
        Para j <- 2 Hasta trunc(i / 2) Hacer
            Si i mod j = 0 Entonces
                flag <- Falso;
            FinSi
        FinPara
        Si flag Entonces
            c <- c + 1;
        FinSi
    FinPara
    Escribir "Cantidad de primos: ", c;
FinProceso
