numero = int(input("ingrese un numero: "))
print("tabla de multiplicar de ", numero)
for i in range (1,13):
    res = numero * i
    print(f"{numero} * {i} = {res}")

