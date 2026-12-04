d = int(input("Dia: "))
m = int(input("Mes: "))
e = ""
if m in (1, 2, 3):
    e = "OTONO" if (m == 3 and d > 20) else "VERANO"
elif m in (4, 5, 6):
    e = "INVIERNO" if (m == 6 and d > 21) else "OTONO"
elif m in (7, 8, 9):
    e = "PRIMAVERA" if (m == 9 and d > 22) else "INVIERNO"
elif m in (10, 11, 12):
    e = "VERANO" if (m == 12 and d > 20) else "PRIMAVERA"
print("Estacion:", e)
