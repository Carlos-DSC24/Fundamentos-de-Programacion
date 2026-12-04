n = int(input("Numero: "))
b = int(input("Base: "))
r = "SI PERTENECE"
while n > 0:
    d = n % 10
    if d >= b:
        r = "NO PERTENECE"
        break
    n //= 10
print("Resultado:", r)
