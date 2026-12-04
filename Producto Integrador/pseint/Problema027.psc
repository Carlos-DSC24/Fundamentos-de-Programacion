Proceso Problema027
    Definir op Como Caracter;
    Definir n1, n2, r Como Entero;
    Escribir "Operador: ";
    Leer op;
    Escribir "Numero 1: ";
    Leer n1;
    Escribir "Numero 2: ";
    Leer n2;
    Segun op Hacer
        "+": r <- n1 + n2;
        "-": r <- n1 - n2;
        "*": r <- n1 * n2;
        "/":
            Si n2 <> 0 Entonces
                r <- trunc(n1 / n2);
            SiNo
                r <- 0;
            FinSi
        De Otro Modo: r <- 0;
    FinSegun
    Escribir "Resultado: ", r;
FinProceso
