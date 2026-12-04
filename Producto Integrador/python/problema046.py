n = int(input("Numero: "))
ni = 0
while n > 0:
    d = n % 10
    ni = (ni * 10) + d
    n //= 10
print("Inverso:", ni)
