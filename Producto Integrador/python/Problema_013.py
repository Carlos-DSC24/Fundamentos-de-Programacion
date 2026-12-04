c = input("Caracter: ").strip().lower()[:1]
r = "ES VOCAL" if c in ("a", "e", "i", "o", "u") else "NO ES VOCAL"
print(f"Resultado: {r}")
