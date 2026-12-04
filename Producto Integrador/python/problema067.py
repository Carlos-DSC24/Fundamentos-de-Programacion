n = int(input("Cantidad de terminos: "))
a, b = 0, 1
for _ in range(n):
    print(a)
    a, b = b, a + b
