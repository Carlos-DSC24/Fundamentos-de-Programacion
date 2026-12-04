n = int(input("Numero: "))
s = sum(i for i in range(1, n // 2 + 1) if n % i == 0)
r = "ES PERFECTO" if (n == s and n > 0) else "NO ES PERFECTO"
print("Resultado:", r)
