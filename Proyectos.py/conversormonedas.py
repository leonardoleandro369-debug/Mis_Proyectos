
soles = int(input("ingrese la cantidad de soles: "))
moneda = input("escriba la moneda a convertir: ")
conversor = soles * moneda 
if moneda == "dolares":
    conversor =  soles * 3.75
    print(f"{soles} en {moneda} = {conversor}")
elif moneda == "euros":
    conversor = soles * 4.20
    print(f"{soles} en {moneda} = {conversor}")


