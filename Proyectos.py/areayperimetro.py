def calcular_area_perimetro(largo, ancho):
    area = largo*ancho
    perimetro = 2*(largo + ancho)
    return area, perimetro 

largo = float(input("Ingrese el largo de un rectangulo: "))
ancho = float(input("Ingrese el ancho de un rectangulo: "))

area, perimetro = calcular_area_perimetro(largo, ancho)
print(f"El area del rectangulo es: {area}")
print(f"El perimetro del rectangulo es: {perimetro}")


















