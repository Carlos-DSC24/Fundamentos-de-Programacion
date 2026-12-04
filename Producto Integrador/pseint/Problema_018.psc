Algoritmo Problema_018
    Definir n1, n2, n3, mayor, menor, inter Como Entero
    Escribir "Numero 1: "
    Leer n1
    Escribir "Numero 2: "
    Leer n2
    Escribir "Numero 3: "
    Leer n3
    Si n1 > n2 Y n1 > n3 Entonces
        mayor <- n1
    SiNo
        Si n2 > n1 Y n2 > n3 Entonces
            mayor <- n2
        SiNo
            mayor <- n3
        FinSi
    FinSi
    Si n1 < n2 Y n1 < n3 Entonces
        menor <- n1
    SiNo
        Si n2 < n1 Y n2 < n3 Entonces
            menor <- n2
        SiNo
            menor <- n3
        FinSi
    FinSi
    inter <- (n1 + n2 + n3) - (mayor + menor)
    Escribir "Orden ascendente: ", menor, ", ", inter, ", ", mayor
FinAlgoritmo
