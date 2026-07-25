from random import randint

def juego_piedra_papel_tijera():
    juego = {1: "tijera", 2: "piedra", 3: "papel", 4: "Exit"}
    puntaje = 0
    intentos = 0
    perdidas = 0

    while True:
        try:
            jugada = int(input("\n 1. tijera, 2. piedra, 3. papel, 4. Exit: "))

            if jugada == 4:
                print("vuelva pronto!")
                break
            if jugada not in {1, 2, 3}:
                intentos -= (1)

            
            maquina = randint(1, 3)
            intentos += 1
            print( f"tu eliges {juego[jugada]} y la computadora juega {juego[maquina]}")

            if jugada == maquina:
                print("EMPATE!")
                intentos -= 1
            elif str(jugada) + str(maquina) in ["13", "21", "32"]:
                print("GANASTE!")
                puntaje += 1
            else :
                print("PERDISTE!")
                perdidas += 1
        except:
            print("opcion invalida")
            break
    
    print(f"tu puntaje total es: , {puntaje}/{intentos}")
    print(f"cantidad de intentos: , {intentos}")
    print(f"cantidad de perdidas: , {perdidas}")
    print("gracias por jugar!")

juego_piedra_papel_tijera()




                

