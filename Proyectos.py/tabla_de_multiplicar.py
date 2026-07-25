
def tabla_de_multiplicar(numero):
    print(f"Tabla de multiplicar del {numero}: ")
    for i in range(1,12):
        resultado = numero * i 
        print(f"{numero} * {i} = {resultado}")

if __name__ == "__main__":
    try:
        numero = int(input("Ingresa un numero para mostrar su tabla de multiplicar: "))
        tabla_de_multiplicar(numero)
    except ValueError:
        print("Error: Por favor ingresa un numero positivo: ")
        














