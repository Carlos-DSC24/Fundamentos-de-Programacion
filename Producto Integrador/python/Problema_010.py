t = int(input("Tiempo en segundos: "))
h = t // 3600
t %= 3600
m = t // 60
s = t % 60
print(f"Horas: {h}")
print(f"Minutos: {m}")
print(f"Segundos: {s}")
