Algoritmo Problema_008
    Definir c, r, t, i, m Como Real
    Escribir "Capital: "
    Leer c
    Escribir "Tasa de interes (%): "
    Leer r
    Escribir "Tiempo (periodos): "
    Leer t
    m <- ((1 + r / 100) ^ t) * c
    i <- m - c
    Escribir "Interes: ", i
    Escribir "Monto: ", m
FinAlgoritmo
