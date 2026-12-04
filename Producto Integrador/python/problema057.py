n = int(input("Numero: "))
c = 0
while True:
    n //= 10
    c += 1
    if n == 0:
        break
print("Cantidad de cifras:", c)
