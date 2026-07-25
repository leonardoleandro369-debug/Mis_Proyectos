def estacion_año(estacion):
    match estacion:
        case t if t >= 1 and t <= 3:
            return "Invierno"
        case t if t >= 4 and t <= 6:
            return "Primavera"
        case t if t >= 7 and t <= 9:
            return "Verano"
        case t if t >= 10 and t <= 12:
            return "otoño"
        case _:
            return "mes invalido"
        
estacion = int(input("ingrese un numero para elegir la estacion: "))
print(estacion_año(estacion))