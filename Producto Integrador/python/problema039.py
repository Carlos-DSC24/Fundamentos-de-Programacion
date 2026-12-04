d = int(input("Dia: "))
m = int(input("Mes: "))
a = int(input("Ano: "))
if m in (1, 3, 5, 7, 8, 10, 12):
    dmax = 31
elif m in (4, 6, 9, 11):
    dmax = 30
else:
    dmax = 29 if (a % 4 == 0 and (a % 100 != 0 or a % 400 == 0)) else 28
d += 1
if d > dmax:
    d = 1
    m += 1
    if m == 13:
        m = 1
        a += 1
print("Dia:", d)
print("Mes:", m)
print("Ano:", a)
