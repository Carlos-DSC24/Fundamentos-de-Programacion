Proceso Problema035
    Definir m, a, d Como Entero;
    Definir ml Como Caracter;
    Escribir "Mes: ";
    Leer m;
    Escribir "Ano: ";
    Leer a;
    Segun m Hacer
        1: d <- 31; ml <- "Enero";
        2:
            Si (a mod 4 = 0) Y ((a mod 100 <> 0) O (a mod 400 = 0)) Entonces
                d <- 29;
            SiNo
                d <- 28;
            FinSi
            ml <- "Febrero";
        3: d <- 31; ml <- "Marzo";
        4: d <- 30; ml <- "Abril";
        5: d <- 31; ml <- "Mayo";
        6: d <- 30; ml <- "Junio";
        7: d <- 31; ml <- "Julio";
        8: d <- 31; ml <- "Agosto";
        9: d <- 30; ml <- "Septiembre";
        10: d <- 31; ml <- "Octubre";
        11: d <- 30; ml <- "Noviembre";
        12: d <- 31; ml <- "Diciembre";
    FinSegun
    Escribir "Mes: ", ml;
    Escribir "Dias: ", d;
FinProceso
