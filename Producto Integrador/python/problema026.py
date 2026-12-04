n = int(input("Numero: "))
dias = {1: "DOMINGO", 2: "LUNES", 3: "MARTES", 4: "MIERCOLES", 5: "JUEVES", 6: "VIERNES", 7: "SABADO"}
d = dias.get(n, "")
print("Dia:", d)
