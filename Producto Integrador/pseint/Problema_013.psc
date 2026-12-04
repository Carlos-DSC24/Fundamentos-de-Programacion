Algoritmo Problema_013
    Definir c, r Como Caracter
    Escribir "Caracter: "
    Leer c
    c <- Minusculas(c)
    Si c = "a" O c = "e" O c = "i" O c = "o" O c = "u" Entonces
        r <- "ES VOCAL"
    SiNo
        r <- "NO ES VOCAL"
    FinSi
    Escribir "Resultado: ", r
FinAlgoritmo
