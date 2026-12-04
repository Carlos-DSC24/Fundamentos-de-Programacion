Proceso Problema032
    Definir d, m Como Entero;
    Definir e Como Caracter;
    Escribir "Dia: ";
    Leer d;
    Escribir "Mes: ";
    Leer m;
    Segun m Hacer
        1, 2, 3:
            e <- "VERANO";
            Si m = 3 Y d > 20 Entonces e <- "OTONO"; FinSi
        4, 5, 6:
            e <- "OTONO";
            Si m = 6 Y d > 21 Entonces e <- "INVIERNO"; FinSi
        7, 8, 9:
            e <- "INVIERNO";
            Si m = 9 Y d > 22 Entonces e <- "PRIMAVERA"; FinSi
        10, 11, 12:
            e <- "PRIMAVERA";
            Si m = 12 Y d > 20 Entonces e <- "VERANO"; FinSi
    FinSegun
    Escribir "Estacion: ", e;
FinProceso
