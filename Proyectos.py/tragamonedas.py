import random
import time

intentos = 0
def tragamonedas():
    global intentos
    ganancia = 25000
    simbolos =  ["🍐", "🍎", "🍇"]
    
    input("\n 🎰 PRESIONE ENTER PARA COMENZAR EL JUEGO!!! 🎰")

    resultado = []
    dinero = int(input("ingrese la cantidad a apostar: "))

    for i in range(3):
        rueda = random.choice(simbolos)
        resultado.append(rueda)
        print(f"{rueda}", end = "", flush = True)
        time.sleep(0.5)


    if resultado[0] == resultado[1] == resultado[2]:
        total = intentos + ganancia
        print("\n JACKPOT!!")
        print("la ganancia es de: " + str(ganancia))
        print("La suma total es de: " + "S/." + str(total) + " soles")
        opcion = int(input("¿desea retirar el monto obtenido (yes = 0/no = 1): "))
        while opcion == 0:
            print("Retirando dinero...")
            time.sleep(2.1)
            print("Cantidad retirada: " + "S/." + str(total) + " soles")
            break
        if not opcion == 1:
            return True
        intentos = 0
        
        return True
    else:
        intentos = intentos + dinero
        return False

        
while True:
    if tragamonedas():
        break

    
        

