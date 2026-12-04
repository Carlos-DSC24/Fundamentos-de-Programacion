SubProceso f <- FactorialRec(n)
    Definir f Como Entero;
    Si n <= 1 Entonces
        f <- 1;
    SiNo
        f <- n * FactorialRec(n - 1);
    FinSi
FinSubProceso

Proceso Problema098
    Definir n Como Entero;
    Escribir "Numero: ";
    Leer n;
    Escribir "Factorial: ", FactorialRec(n);
FinProceso
