a = [[int(input(f"A[{f},{c}]: ")) for c in range(2)] for f in range(2)]
b = [[int(input(f"B[{f},{c}]: ")) for c in range(2)] for f in range(2)]
s = [[a[f][c] + b[f][c] for c in range(2)] for f in range(2)]
print("Matriz suma:")
for fila in s:
    print(" ".join(map(str, fila)))
