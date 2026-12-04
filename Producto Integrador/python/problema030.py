m = int(input("Mes: "))
if m in (1, 2, 3):
    e = "VERANO"
elif m in (4, 5, 6):
    e = "OTONO"
elif m in (7, 8, 9):
    e = "INVIERNO"
elif m in (10, 11, 12):
    e = "PRIMAVERA"
else:
    e = ""
print("Estacion:", e)
