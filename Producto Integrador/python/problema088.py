m = [[int(input(f"M[{f},{c}]: ")) for c in range(3)] for f in range(2)]
for c in range(3):
    scol = sum(m[f][c] for f in range(2))
    print(f"Suma columna {c}:", scol)
