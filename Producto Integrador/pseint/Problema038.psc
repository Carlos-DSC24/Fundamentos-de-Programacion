Proceso Problema038
    Definir d, m, a Como Entero;
    Definir ml Como Caracter;
    Escribir "Dia: ";
    Leer d;
    Escribir "Mes: ";
    Leer m;
    Escribir "Ano: ";
    Leer a;
    Segun m Hacer
        1: ml <- "Enero"; 2: ml <- "Febrero"; 3: ml <- "Marzo";
        4: ml <- "Abril"; 5: ml <- "Mayo"; 6: ml <- "Junio";
        7: ml <- "Julio"; 8: ml <- "Agosto"; 9: ml <- "Septiembre";
        10: ml <- "Octubre"; 11: ml <- "Noviembre"; 12: ml <- "Diciembre";
        De Otro Modo: ml <- "";
    FinSegun
    Escribir d, " de ", ml, " de ", a;
FinProceso
