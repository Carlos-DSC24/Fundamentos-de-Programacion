def potencia_rec(b, e):
    return 1 if e == 0 else b * potencia_rec(b, e - 1)

b = int(input("Base: "))
e = int(input("Exponente: "))
print("Potencia:", potencia_rec(b, e))
