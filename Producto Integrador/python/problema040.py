n = int(input("Numero: "))
miles = ["", "M", "MM", "MMM"]
centenas = ["", "C", "CC", "CCC", "CD", "D", "DC", "DCC", "DCCC", "CM"]
decenas = ["", "X", "XX", "XXX", "XL", "L", "LX", "LXX", "LXXX", "XC"]
unidades = ["", "I", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX"]
r = miles[n // 1000] + centenas[(n % 1000) // 100] + decenas[(n % 100) // 10] + unidades[n % 10]
print("Romano:", r)
