def fibonacci_rec(n):
    return n if n <= 1 else fibonacci_rec(n - 1) + fibonacci_rec(n - 2)

n = int(input("Posicion: "))
print("Fibonacci:", fibonacci_rec(n))
