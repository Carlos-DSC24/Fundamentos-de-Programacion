n1 = int(input("Numero 1: "))
n2 = int(input("Numero 2: "))
a, b = n1, n2
while b != 0:
    a, b = b, a % b
mcm = (n1 * n2) // a
print("MCM:", mcm)
