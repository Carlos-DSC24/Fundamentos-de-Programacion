Proceso Problema033
    Definir c, n Como Caracter;
    Definir p Como Entero;
    Escribir "Colegio (N/P): ";
    Leer c;
    Escribir "Nivel (A/B/C): ";
    Leer n;
    p <- 0;
    Segun c Hacer
        "N":
            Segun n Hacer
                "A": p <- 300;
                "B": p <- 200;
                "C": p <- 100;
            FinSegun
        "P":
            Segun n Hacer
                "A": p <- 400;
                "B": p <- 300;
                "C": p <- 200;
            FinSegun
    FinSegun
    Escribir "Importe a pagar: ", p;
FinProceso
