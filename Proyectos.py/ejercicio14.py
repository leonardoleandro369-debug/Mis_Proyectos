def generar_matriz_identidad(n):
    matriz = [[1 if i == j else 0 for j in range(n)] for i in range(n)]
    return matriz 
n = int(input("ingrese el tamano de la matriz identidad: "))
matriz = generar_matriz_identidad(n)
for fila in matriz:
    print(fila)