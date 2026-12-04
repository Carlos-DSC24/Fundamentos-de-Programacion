Proceso Problema036
    Definir e, p Como Entero;
    Definir c Como Caracter;
    Escribir "Empresa (1/2/3): ";
    Leer e;
    Escribir "Producto (101/102/103): ";
    Leer p;
    c <- "";
    Segun e Hacer
        1:
            Segun p Hacer
                101: c <- "EXCELENTE";
                102: c <- "BUENA";
                103: c <- "REGULAR";
            FinSegun
        2:
            Segun p Hacer
                101: c <- "BUENA";
                102: c <- "REGULAR";
                103: c <- "MALA";
            FinSegun
        3:
            Segun p Hacer
                101: c <- "REGULAR";
                102: c <- "MALA";
                103: c <- "PESIMA";
            FinSegun
    FinSegun
    Escribir "Calidad: ", c;
FinProceso
