n = int(input("Numero de 5 digitos: "))
ni = 0
for _ in range(4):
    ni = ni * 10 + (n % 10)
    n //= 10
ni = ni * 10 + n
print(f"Inverso: {ni}")
