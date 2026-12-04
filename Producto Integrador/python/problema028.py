c = int(input("Canal: "))
canales = {
    2: "FRECUENCIA LATINA",
    4: "AMERICA TELEVISION",
    5: "PANAMERICANA TELEVISION",
    7: "TV PERU",
    9: "ANDINA DE TELEVISION",
    11: "RED GLOBAL",
    13: "URANIO 15"
}
n = canales.get(c, "NO ES UN CANAL VALIDO")
print("Nombre:", n)
