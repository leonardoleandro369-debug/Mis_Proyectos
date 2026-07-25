#calcule la media de una lista de numeros
numeros = [12, 24, 48, 96, 192, 384]
if len(numeros) % 2 == 0:
    media = (numeros.pop(3) + numeros.pop(4))/2
    print("la media de la lista es: ", media)
else:
    print("el numero del centro es: ", numeros.pop(5))

















