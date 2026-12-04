t = int(input("Temperatura: "))
if t < 10:
    c = "FRIO"
elif t <= 20:
    c = "NUBLADO"
elif t <= 30:
    c = "CALOR"
else:
    c = "TROPICAL"
print("Clima:", c)
