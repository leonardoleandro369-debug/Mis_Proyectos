def mensaje_calificacion(nota):
    match nota:
        case (nota) if nota >= 90:
            return "EXCELENTE!"
        case (nota) if nota >= 70 and nota <= 89:
            return "BIEN!"
        case (nota) if nota >= 50 and nota <= 69:
            return "SUFICIENTE"
        case (nota) if nota < 50:
            return "INSUFICIENTE"
        
nota = int(input("ingrese la nota: "))
print(mensaje_calificacion(nota))