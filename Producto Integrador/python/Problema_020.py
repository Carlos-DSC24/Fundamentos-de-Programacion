c = float(input("Consumo: "))
d = c * 0.10 if c <= 100 else (c * 0.20 if c <= 200 else c * 0.30)
i = (c - d) * 0.19
p = c - d + i
print(f"Descuento: {d:.2f}
Impuesto: {i:.2f}
Importe a pagar: {p:.2f}")
