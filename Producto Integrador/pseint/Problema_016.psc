Algoritmo Problema_016
    Definir n1, n2, n3, m Como Entero
    Escribir "Numero 1: "
    Leer n1
    Escribir "Numero 2: "
    Leer n2
    Escribir "Numero 3: "
    Leer n3
    Si n1 > n2 Y n1 > n3 Entonces
        m <- n1
    SiNo
        Si n2 > n1 Y n2 > n3 Entonces
            m <- n2
        SiNo
            m <- n3
        FinSi
    FinSi
    Escribir "Mayor: ", m
FinAlgoritmo
