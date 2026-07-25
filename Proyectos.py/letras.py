def contar_letras(cadena):
    contador = {}
    for caracter in cadena:
        if caracter in contador:
            contador[caracter] += 1
        else:
            contador[caracter] = 1

    return contador 

texto = input("Ingrese una cadena de texto: ")
resultado = contar_letras(texto)
for letra, cantidad in resultado.items():
    print(f"'{letra}' aparece {cantidad} veces")


