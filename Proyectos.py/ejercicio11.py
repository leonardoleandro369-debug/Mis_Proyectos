numeros = int(input("ingrese un valor limite: "))
def es_primo(numeros):
    if numeros < 2:
        return False
    for m in range(2, numeros):
        if numeros % m == 0:
            return False
    return True

primos = [x for x in range(numeros) if es_primo(x)]
print(f"numeros primos: {primos}" )
