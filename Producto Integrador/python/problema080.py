a = [int(input(f"Numero {i + 1}: ")) for i in range(5)]
c = sum(1 for x in a if x > 0)
p = (c * 100.0) / len(a)
print(f"Porcentaje positivos: {p}%")
