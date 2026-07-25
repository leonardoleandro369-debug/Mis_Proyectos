import time

mytime = int(input("ingrese el tiempo en segundos: "))
for i in range(mytime, 0, -1):
    segundos = i % 60
    minutos = int(i / 60) % 60
    horas = int(i / 3600)
    print(f"{horas:02}:{minutos:02}:{segundos:02}")
    time.sleep(0.5)

print("TIME'S UP ")















