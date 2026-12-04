n1 = int(input("Numero 1: "))
n2 = int(input("Numero 2: "))
s1 = sum(i for i in range(1, n1 // 2 + 1) if n1 % i == 0)
s2 = sum(i for i in range(1, n2 // 2 + 1) if n2 % i == 0)
r = "SON AMIGOS" if (n1 == s2 and n2 == s1) else "NO SON AMIGOS"
print("Resultado:", r)
