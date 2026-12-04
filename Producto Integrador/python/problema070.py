n = int(input("Terminos: "))
pi = 0.0
sig = 1
for i in range(1, n + 1):
    pi += sig * (4.0 / (2 * i - 1))
    sig *= -1
print("Valor de PI:", pi)
