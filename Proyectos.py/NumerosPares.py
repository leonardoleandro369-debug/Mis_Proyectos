def encontrar_pares_y_promedio(numeros):
    numeros_pares = [num for num in numeros if num%2 == 0]
    if len(numeros_pares) > 0:
        promedio = sum(numeros_pares) / len(numeros_pares)
    else:
        promedio = 0 

    return numeros_pares, promedio

def obtener_numeros_del_usuario():
    numeros = []
    while True:
        try:
            num = int(input("Ingrese un numero (o ingresa el 0 para terminar): "))
            if num == 0:
                break
            numeros.append(num)
        except ValueError:
            print("ERROR, INGRESA UN NUMERO ENTERO: ")

    return numeros

numeros_ingresados = obtener_numeros_del_usuario()

pares, promedio = encontrar_pares_y_promedio(numeros_ingresados)

print(f"Numeros ingresados: {numeros_ingresados}")
print(f"Numeros pares encontrados: {pares}")
print(f"Promedio de los numeros pares: {promedio}")






















