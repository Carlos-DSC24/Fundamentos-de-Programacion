m = [[int(input(f"M[{f},{c}]: ")) for c in range(3)] for f in range(2)]
t = [[m[f][c] for f in range(2)] for c in range(3)]
print("Matriz transpuesta:")
for fila in t:
    print(" ".join(map(str, fila)))
