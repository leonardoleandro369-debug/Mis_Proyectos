import random 
def adivina_numero():
    numero_secreto = random.randint(1,100)
    intento = None

    while intento != numero_secreto:
        intento = int(input("adivina el numero entre 1 y 100: "))
        if intento < numero_secreto:
            print("demasiado bajo. intenta de nuevo")
        elif intento > numero_secreto:
            print("demasiado alto. intentalo de nuevo")

    print("!felicidades! haza adivinado el numero")

adivina_numero()