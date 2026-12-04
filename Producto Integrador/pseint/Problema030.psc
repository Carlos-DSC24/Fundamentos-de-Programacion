Proceso Problema030
    Definir m Como Entero;
    Definir e Como Caracter;
    Escribir "Mes: ";
    Leer m;
    Segun m Hacer
        1, 2, 3: e <- "VERANO";
        4, 5, 6: e <- "OTONO";
        7, 8, 9: e <- "INVIERNO";
        10, 11, 12: e <- "PRIMAVERA";
        De Otro Modo: e <- "";
    FinSegun
    Escribir "Estacion: ", e;
FinProceso
