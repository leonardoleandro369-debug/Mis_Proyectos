def dia_de_la_semana(semanas):
    match semanas:
        case 1:
            return "lunes"
        case 2:
            return "martes"
        case 3:
            return "miercoles"
        case 4:
            return "jueves"
        case 5:
            return "viernes"
        case 6:
            return "sabado"
        case 7:
            return "domingo"
        
semanas = int(input("ingrese un numero: "))
print(dia_de_la_semana(semanas))