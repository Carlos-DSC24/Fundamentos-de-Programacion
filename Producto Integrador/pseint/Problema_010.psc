Algoritmo Problema_010
    Definir t, h, m, s Como Entero
    Escribir "Tiempo en segundos: "
    Leer t
    h <- trunc(t / 3600)
    t <- t MOD 3600
    m <- trunc(t / 60)
    s <- t MOD 60
    Escribir "Horas: ", h
    Escribir "Minutos: ", m
    Escribir "Segundos: ", s
FinAlgoritmo
