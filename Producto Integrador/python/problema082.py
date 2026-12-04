m = [[int(input(f"Elemento [{f},{c}]: ")) for c in range(2)] for f in range(2)]
s = sum(sum(fila) for fila in m)
print("Suma matriz:", s)
