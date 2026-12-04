p = int(input("Puntaje: "))
if p <= 39:
    c = "Sin premio"
elif p <= 69:
    c = "Un polo"
elif p <= 89:
    c = "Una gorra"
else:
    c = "Una mochila"
print("Premio:", c)
