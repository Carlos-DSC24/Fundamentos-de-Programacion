h = int(input("Hora: "))
m = int(input("Minuto: "))
s = int(input("Segundo: "))
s += 1
if s == 60:
    s = 0
    m += 1
    if m == 60:
        m = 0
        h += 1
        if h == 24:
            h = 0
print("Hora:", h)
print("Minuto:", m)
print("Segundo:", s)
