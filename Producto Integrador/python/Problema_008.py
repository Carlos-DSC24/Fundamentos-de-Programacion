c = float(input("Capital: "))
r = float(input("Tasa de interes (%): "))
t = float(input("Tiempo: "))
m = ((1 + r / 100) ** t) * c
i = m - c
print(f"Interes: {i:.2f}")
print(f"Monto: {m:.2f}")
