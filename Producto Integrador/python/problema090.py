m = [[int(input(f"M[{f},{c}]: ")) for c in range(3)] for f in range(3)]
sim = all(m[f][c] == m[c][f] for f in range(3) for c in range(3))
print("ES SIMETRICA" if sim else "NO ES SIMETRICA")
