a = [int(input(f"Numero {i + 1}: ")) for i in range(5)]
cp = sum(1 for x in a if x % 2 == 0)
ci = len(a) - cp
print("Pares:", cp)
print("Impares:", ci)
