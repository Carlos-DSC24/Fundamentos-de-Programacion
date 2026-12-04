ni = int(input("Numero inicial: "))
nf = int(input("Numero final: "))
cp = 0
cn = 0
for i in range(ni, nf + 1):
    if i > 0:
        cp += 1
    elif i < 0:
        cn += 1
print("Cantidad positivos:", cp)
print("Cantidad negativos:", cn)
