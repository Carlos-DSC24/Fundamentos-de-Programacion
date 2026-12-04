m = [[int(input(f"Elemento [{f},{c}]: ")) for c in range(3)] for f in range(3)]
s = sum(m[i][i] for i in range(3))
print("Suma diagonal principal:", s)
