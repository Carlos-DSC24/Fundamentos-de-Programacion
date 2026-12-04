m = [[int(input(f"M[{f},{c}]: ")) for c in range(3)] for f in range(2)]
for f in range(2):
    print(f"Suma fila {f}:", sum(m[f]))
