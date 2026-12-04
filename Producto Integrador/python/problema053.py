ni = int(input("Numero inicial: "))
nf = int(input("Numero final: "))
c = 0
for i in range(ni, nf + 1):
    if i % 5 == 0:
        c += 1
print("Cantidad:", c)
