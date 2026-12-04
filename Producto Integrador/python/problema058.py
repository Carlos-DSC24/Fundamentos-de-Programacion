n = int(input("Numero: "))
flag = n > 1
for i in range(2, n // 2 + 1):
    if n % i == 0:
        flag = False
        break
r = "ES PRIMO" if flag else "NO ES PRIMO"
print("Resultado:", r)
