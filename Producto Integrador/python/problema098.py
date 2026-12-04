def factorial_rec(n):
    return 1 if n <= 1 else n * factorial_rec(n - 1)

n = int(input("Numero: "))
print("Factorial:", factorial_rec(n))
