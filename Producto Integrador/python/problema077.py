a = [int(input(f"Numero {i + 1}: ")) for i in range(5)]
for i in range(4):
    for j in range(4 - i):
        if a[j] > a[j + 1]:
            a[j], a[j + 1] = a[j + 1], a[j]
print("Arreglo ordenado:")
for x in a:
    print(x)
