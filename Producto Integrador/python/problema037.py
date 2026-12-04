d1 = int(input("Dado 1: "))
d2 = int(input("Dado 2: "))
d3 = int(input("Dado 3: "))
seises = [d1, d2, d3].count(6)
if seises == 3:
    r = "ORO"
elif seises == 2:
    r = "PLATA"
elif seises == 1:
    r = "BRONCE"
else:
    r = "PERDIO"
print("Resultado:", r)
