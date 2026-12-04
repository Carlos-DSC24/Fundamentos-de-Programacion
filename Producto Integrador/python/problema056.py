n1 = int(input("Numero 1: "))
n2 = int(input("Numero 2: "))
c = 0
while n1 >= n2:
    n1 -= n2
    c += 1
print("Cociente:", c)
print("Residuo:", n1)
