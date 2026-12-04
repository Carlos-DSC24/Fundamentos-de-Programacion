a = [int(input(f"Numero {i + 1}: ")) for i in range(5)]
b = int(input("Numero a buscar: "))
if b in a:
    print("Encontrado en posicion:", a.index(b))
else:
    print("No encontrado")
