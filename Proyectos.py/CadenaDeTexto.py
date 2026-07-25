def analiza_texto(texto):
    vocales = 'aeiouAEIOU'
    cantidad_vocales = 0
    cantidad_consonantes = 0 
    cantidad_espacios= 0 

    for caracter in texto:
        if caracter .isalpha():
            if caracter in vocales:
                cantidad_vocales += 1
            else:
                cantidad_consonantes += 1 
        elif caracter.isspace():
            cantidad_espacios += 1

    return cantidad_vocales, cantidad_consonantes, cantidad_espacios

texto = input("ingrese una cadena de texto: ")
vocales, consonantes, espacios = analiza_texto(texto)
print(f"vocales: {vocales}, consonantes: {consonantes}, espacios: {espacios}")