DG, DA, RG, RA = 0.15, 0.2, 0.1, 0.05
mc = float(input("Monto de compra: "))
tc = input("Tipo de cliente (G/A): ")[0]
fp = input("Forma de pago (C/P): ")[0]
if tc == 'G':
    if fp == 'C':
        m = mc * DG
        tp = mc - m
        print("Descuento 15%:", m)
    else:
        m = mc * RG
        tp = mc + m
        print("Recargo 10%:", m)
else:
    if fp == 'C':
        m = mc * DA
        tp = mc - m
        print("Descuento 20%:", m)
    else:
        m = mc * RA
        tp = mc + m
        print("Recargo 5%:", m)
print("Total a pagar:", tp)
