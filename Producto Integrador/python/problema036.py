e = int(input("Empresa (1/2/3): "))
p = int(input("Producto (101/102/103): "))
calidad = {
    (1, 101): "EXCELENTE", (1, 102): "BUENA", (1, 103): "REGULAR",
    (2, 101): "BUENA", (2, 102): "REGULAR", (2, 103): "MALA",
    (3, 101): "REGULAR", (3, 102): "MALA", (3, 103): "PESIMA"
}
c = calidad.get((e, p), "")
print("Calidad:", c)
