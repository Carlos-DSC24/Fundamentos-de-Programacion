n = int(input("Numero: "))
b = int(input("Base origen: "))
n10 = 0
p = 1
while n > 0:
    d = n % 10
    n10 += d * p
    p *= b
    n //= 10
print("Numero base 10:", n10)
