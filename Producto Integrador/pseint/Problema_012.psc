Algoritmo Problema_012
    Definir n Como Entero
    Definir r Como Caracter
    Escribir "Numero: "
    Leer n
    Si n > 0 Entonces
        r <- "POSITIVO"
    SiNo
        Si n < 0 Entonces
            r <- "NEGATIVO"
        SiNo
            r <- "NEUTRO"
        FinSi
    FinSi
    Escribir "Resultado: ", r
FinAlgoritmo
