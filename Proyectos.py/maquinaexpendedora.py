def maquina_expendedora(opcion):
    print("seleccione una opcion: ")
    print("[A1] [A2] [A3] [A4] ")
    print("[B1] [B2] [B3] [B4] ")
    print("[C1] [C2] [C3] [C4] ")
    print("[D1] [D2] [D3] [D4] ")
    opcion = input("OPCION: ")
    if opcion == "A1" or opcion == "A2" or opcion == "A3" or opcion == "A4":
        print("(chocolate) (galleta) (frugos) (doritos)")
        print("elegir: (A1 = chocolate) (A2 = galleta) (A3 = frugos) (A4 = doritos)")
        print("1.-Comprar")
        print("2.-Salir")
        boton = int(input("presione 1 o 2: "))
        if boton == 1:
            return print("GRACIAS POR SU COMPRA! ")
        elif boton == 2:
            return print("GRACIAS, VUELVA PRONTO!")
        else:
            return print("opcion no encontrada")
    elif opcion == "B1" or opcion == "B2" or opcion == "B3" or opcion == "B4":
        print("(piqueos) (soda) (takis) (picaras)")
        print("1.-Comprar")
        print("2.-Salir")
        boton = int(input("presione 1 o 2: "))
        if boton == 1:
            return print("GRACIAS POR SU COMPRA! ")
        elif boton == 2:
            return print("GRACIAS, VUELVA PRONTO!")
        else:
            return print("opcion no encontrada")
    elif opcion == "C1" or opcion == "C2" or opcion == "C3" or opcion == "C4":
        print("(popcorn) (sublime) (kit-kat) (cifrut)")
        print("1.-Comprar")
        print("2.-Salir")
        boton = int(input("presione 1 o 2: "))
        if boton == 1:
            return print("GRACIAS POR SU COMPRA! ")
        elif boton == 2:
            return print("GRACIAS, VUELVA PRONTO!")
        else:
            return print("opcion no encontrada")
    elif opcion == "D1" or opcion == "D2" or opcion == "D3" or opcion == "D4":
        print("(FIELD) (OREO) (BLACKOUT) (RITZ)")
        print("1.-Comprar")
        print("2.-Salir")
        boton = int(input("presione 1 o 2: "))
        if boton == 1:
            return print("GRACIAS POR SU COMPRA! ")
        elif boton == 2:
            return print("GRACIAS, VUELVA PRONTO!")
        else:
            return print("opcion no encontrada")
        
maquina_expendedora('opcion')


