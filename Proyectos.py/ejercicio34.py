def elementos_pares(numeros):
    for i in range(0, numeros + 1):
        if i % 2 == 0:
            print(i)

numeros = int(input("ingrese un numero limite: "))
elementos_pares(numeros)
