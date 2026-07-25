def separar_pares_impares(numeros):
    pares = []
    impares = []
    for numero in numeros:
        if numero%2 == 0:
            pares.append(numero)

        else:
            impares.append(numero)
    return pares, impares

numeros = [int(x) for x in input("Ingrese una lista de numeros separados por espacio: ").split()]
pares, impares = separar_pares_impares(numeros)
print(f"numeros pares: {pares}")
print(f"numeros impares: {impares}")










