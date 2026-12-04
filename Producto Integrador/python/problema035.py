m = int(input("Mes: "))
a = int(input("Ano: "))
feb = 29 if (a % 4 == 0 and (a % 100 != 0 or a % 400 == 0)) else 28
info = {
    1: (31, "Enero"), 2: (feb, "Febrero"), 3: (31, "Marzo"),
    4: (30, "Abril"), 5: (31, "Mayo"), 6: (30, "Junio"),
    7: (31, "Julio"), 8: (31, "Agosto"), 9: (30, "Septiembre"),
    10: (31, "Octubre"), 11: (30, "Noviembre"), 12: (31, "Diciembre")
}
d, ml = info.get(m, (0, ""))
print("Mes:", ml)
print("Dias:", d)
