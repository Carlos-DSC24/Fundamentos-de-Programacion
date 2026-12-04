Proceso Problema039
    Definir d, m, a, dmax Como Entero;
    Escribir "Dia: ";
    Leer d;
    Escribir "Mes: ";
    Leer m;
    Escribir "Ano: ";
    Leer a;
    Segun m Hacer
        1, 3, 5, 7, 8, 10, 12: dmax <- 31;
        4, 6, 9, 11: dmax <- 30;
        2:
            Si (a mod 4 = 0) Y ((a mod 100 <> 0) O (a mod 400 = 0)) Entonces
                dmax <- 29;
            SiNo
                dmax <- 28;
            FinSi
    FinSegun
    d <- d + 1;
    Si d > dmax Entonces
        d <- 1;
        m <- m + 1;
        Si m = 13 Entonces
            m <- 1;
            a <- a + 1;
        FinSi
    FinSi
    Escribir "Dia: ", d;
    Escribir "Mes: ", m;
    Escribir "Ano: ", a;
FinProceso
