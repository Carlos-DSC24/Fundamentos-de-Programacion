import math
a = float(input("a: "))
b = float(input("b: "))
c = float(input("c: "))
d = (b ** 2) - 4 * a * c
if a != 0 and d >= 0:
    x1 = (-b + math.sqrt(d)) / (2 * a)
    x2 = (-b - math.sqrt(d)) / (2 * a)
else:
    x1, x2 = 0, 0
print("x1:", x1)
print("x2:", x2)
