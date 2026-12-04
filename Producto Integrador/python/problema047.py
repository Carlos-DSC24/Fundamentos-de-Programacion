n = int(input("Numero: "))
t = n
ni = 0
while t > 0:
    d = t % 10
    ni = (ni * 10) + d
    t //= 10
r = "ES CAPICUA" if n == ni else "NO ES CAPICUA"
print("Resultado:", r)
