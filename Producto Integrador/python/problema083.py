m = [[int(input(f"Elemento [{f},{c}]: ")) for c in range(2)] for f in range(2)]
may = max(max(fila) for fila in m)
print("Mayor:", may)
