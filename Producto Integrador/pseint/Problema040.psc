Proceso Problema040
    Definir n, u, d, c, m Como Entero;
    Definir r Como Caracter;
    Escribir "Numero: ";
    Leer n;
    u <- n mod 10; n <- trunc(n / 10);
    d <- n mod 10; n <- trunc(n / 10);
    c <- n mod 10; n <- trunc(n / 10);
    m <- n mod 10;
    r <- "";
    Segun m Hacer
        1: r <- r + "M"; 2: r <- r + "MM"; 3: r <- r + "MMM";
    FinSegun
    Segun c Hacer
        1: r <- r + "C"; 2: r <- r + "CC"; 3: r <- r + "CCC"; 4: r <- r + "CD"; 5: r <- r + "D";
        6: r <- r + "DC"; 7: r <- r + "DCC"; 8: r <- r + "DCCC"; 9: r <- r + "CM";
    FinSegun
    Segun d Hacer
        1: r <- r + "X"; 2: r <- r + "XX"; 3: r <- r + "XXX"; 4: r <- r + "XL"; 5: r <- r + "L";
        6: r <- r + "LX"; 7: r <- r + "LXX"; 8: r <- r + "LXXX"; 9: r <- r + "XC";
    FinSegun
    Segun u Hacer
        1: r <- r + "I"; 2: r <- r + "II"; 3: r <- r + "III"; 4: r <- r + "IV"; 5: r <- r + "V";
        6: r <- r + "VI"; 7: r <- r + "VII"; 8: r <- r + "VIII"; 9: r <- r + "IX";
    FinSegun
    Escribir "Romano: ", r;
FinProceso
