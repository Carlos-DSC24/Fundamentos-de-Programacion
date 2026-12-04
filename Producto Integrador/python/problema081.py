m = [[int(input(f"Elemento [{f},{c}]: ")) for c in range(2)] for f in range(2)]
for fila in m:
    print(" ".join(map(str, fila)))
