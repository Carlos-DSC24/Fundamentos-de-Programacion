n = int(input("Numero: "))
c = sum(1 for i in range(1, n + 1) if n % i == 0)
print("Cantidad divisores:", c)
