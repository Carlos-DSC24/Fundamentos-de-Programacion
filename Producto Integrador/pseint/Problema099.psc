SubProceso r <- FibonacciRec(n)
    Definir r Como Entero;
    Si n <= 1 Entonces
        r <- n;
    SiNo
        r <- FibonacciRec(n - 1) + FibonacciRec(n - 2);
    FinSi
FinSubProceso

Proceso Problema099
    Definir n Como Entero;
    Escribir "Posicion: ";
    Leer n;
    Escribir "Fibonacci: ", FibonacciRec(n);
FinProceso
