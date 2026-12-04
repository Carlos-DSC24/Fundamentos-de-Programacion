ni = int(input("Numero inicial: "))
nf = int(input("Numero final: "))
c = 0
i = ni
while i <= nf:
    if i % 5 == 0:
        c += 1
    i += 1
print("Cantidad:", c)
