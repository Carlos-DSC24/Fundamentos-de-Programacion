n = int(input("Numero base 10: "))
b = int(input("Base destino: "))
nb = 0
p = 1
while n > 0:
    d = n % b
    nb += d * p
    p *= 10
    n //= b
print("Numero convertido:", nb)
