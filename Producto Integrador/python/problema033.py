c = input("Colegio (N/P): ")[0]
n = input("Nivel (A/B/C): ")[0]
tarifas = {
    ('N', 'A'): 300, ('N', 'B'): 200, ('N', 'C'): 100,
    ('P', 'A'): 400, ('P', 'B'): 300, ('P', 'C'): 200
}
p = tarifas.get((c, n), 0)
print("Importe a pagar:", p)
