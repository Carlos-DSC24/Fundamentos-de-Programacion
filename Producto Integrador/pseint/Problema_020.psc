Algoritmo Problema_020
    Definir c, d, i, p Como Real
    Escribir "Consumo: "
    Leer c
    Si c <= 100 Entonces
        d <- c * 0.10
    SiNo
        Si c <= 200 Entonces
            d <- c * 0.20
        SiNo
            d <- c * 0.30
        FinSi
    FinSi
    i <- (c - d) * 0.19
    p <- c - d + i
    Escribir "Descuento: ", d
    Escribir "Impuesto: ", i
    Escribir "Importe a pagar: ", p
FinAlgoritmo
