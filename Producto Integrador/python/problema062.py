b = int(input("Base: "))
e = int(input("Exponente: "))
p = 1
for _ in range(e):
    p *= b
print("Potencia:", p)
