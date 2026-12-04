a = [[int(input(f"A[{f},{c}]: ")) for c in range(2)] for f in range(2)]
b = [[int(input(f"B[{f},{c}]: ")) for c in range(2)] for f in range(2)]
p = [[sum(a[f][k] * b[k][c] for k in range(2)) for c in range(2)] for f in range(2)]
print("Matriz producto:")
for fila in p:
    print(" ".join(map(str, fila)))
