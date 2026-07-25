
def mostrar_opciones (a, b, c, d) :
    print("a) ", a)
    print("b) ", b)
    print("c) ", c)
    print("d) ", d)
    
def quiz():
    print("hola, soy jarvis y Bienvenido a este Quiz")
    print("cada pregunta vale 2 puntos:")
    respuesta = input("estas listo: (si/no)")
    instruccion = "escribir las respuestas, No escribir las opciones"

    puntaje = 0
    total = 4

    respuestas_correctas = ["java", "nikola tesla", "inteligencia artificial", "bitcoin"]

    if respuesta.lower().strip() == "si":
        print(instruccion)
        print("\n1. cual es el mejor lenguaje de programacion hasta la fecha?")
        mostrar_opciones("python", "java", "C++", "php")
        res = input(">>>").lower().strip()
        if res == respuestas_correctas[0]:
            puntaje = puntaje + 2
            print("correcto!")
        else :
            print("incorrecto!")
        print(instruccion)
        print("\n2. quien es el mejor inventor de toda la historia?")
        mostrar_opciones("albert einstein", "isaac newton", "nikola tesla", "elon musk")
        res = input(">>>").lower().strip()
        if res == respuestas_correctas[1]:
                puntaje = puntaje + 2
                print("correcto!")
        else :
                print("incorrecto!")
        print(instruccion)

        print("\n3. cual es la tecnologia mas moderna en la actualidad?")
        mostrar_opciones("programacion", "ciberseguridad", "base de datos", "inteligencia artificial" )
        res = input(">>>").lower().strip()
        if res == respuestas_correctas[2]:
                    puntaje = puntaje + 2
                    print("correcto!")
        else :
                    print("incorrecto!")
                    
        print(instruccion)
        print("\n4. como se le llama la moneda digital?")
        mostrar_opciones("botcoin", "bitcoin", "coinbot", "netcoin")
        res = input(">>>").lower().strip()
        if res == respuestas_correctas[3]:
                    puntaje = puntaje + 2
                    print("correcto!")
        else:
                    print("incorrecto!")

        print("\n Tu puntaje final es de", puntaje, "de", total * 2)

        if puntaje < 6:
            print("tu puntaje es muy bajo, suerte para la proxima!")
        else :
            if puntaje ==6:
                    print("tu puntaje es de 6/8, vas bien")
            else :
                    if puntaje > 8:
                            print("felicidades, tienes puntaje perfecto")
    else :
           print("vuelve pronto!")
quiz()

                            




                

