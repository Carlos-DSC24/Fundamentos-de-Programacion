Algoritmo Problema_006
    Definir n, r, ni Como Entero
    Escribir "Numero de 5 digitos: "
    Leer n
    ni <- 0
    r <- n MOD 10; n <- trunc(n / 10); ni <- ni * 10 + r
    r <- n MOD 10; n <- trunc(n / 10); ni <- ni * 10 + r
    r <- n MOD 10; n <- trunc(n / 10); ni <- ni * 10 + r
    r <- n MOD 10; n <- trunc(n / 10); ni <- ni * 10 + r
    ni <- ni * 10 + n
    Escribir "Inverso: ", ni
FinAlgoritmo
