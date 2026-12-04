n = int(input("Terminos: "))
e = 1.0
f = 1
for i in range(1, n + 1):
    f *= i
    e += 1.0 / f
print("Valor de e:", e)
