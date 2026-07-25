def celsius_fahrenheit(celsius):
    fahrenheit = (celsius * 9/5) + 32
    return fahrenheit

celsius = float(input("Ingrese la temperatura en grados Celsius: "))
fahrenheit = celsius_fahrenheit(celsius)
print(f"{celsius} grados Celsius equivalen a {fahrenheit} grados fahrenheit")

