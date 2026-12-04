n = int(input("Numero: "))
c = 0
for i in range(2, n + 1):
    flag = True
    for j in range(2, i // 2 + 1):
        if i % j == 0:
            flag = False
            break
    if flag:
        c += 1
print("Cantidad de primos:", c)
