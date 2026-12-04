n = int(input("Cantidad de terminos: "))
a, b, s = 0, 1, 0
for _ in range(n):
    s += a
    a, b = b, a + b
print("Suma Fibonacci:", s)
