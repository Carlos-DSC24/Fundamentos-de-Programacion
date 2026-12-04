cad = input("Cadena: ").lower()
v = sum(1 for c in cad if c in "aeiou")
print("Vocales:", v)
