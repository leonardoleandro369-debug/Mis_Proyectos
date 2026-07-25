import time


def cronometro():
    inicio = int(input("digite un valor para iniciar el cronometro: "))
    for i in range(inicio, 0, -1):
        s = i % 60 
        m = int(i / 60) % 60
        print(f"00:{m:02}:{s:02}")
        time.sleep(0.5)

cronometro()
print("TIEMPO FINALIZADO!")    

