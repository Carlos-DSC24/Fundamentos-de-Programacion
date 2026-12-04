op = input("Operador: ")[0]
n1 = int(input("Numero 1: "))
n2 = int(input("Numero 2: "))
if op == '+':
    r = n1 + n2
elif op == '-':
    r = n1 - n2
elif op == '*':
    r = n1 * n2
elif op == '/':
    r = n1 // n2 if n2 != 0 else 0
else:
    r = 0
print("Resultado:", r)
