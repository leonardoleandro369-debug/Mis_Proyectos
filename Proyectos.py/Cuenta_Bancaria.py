import time
import tkinter as tk
from tkinter import filedialog
from PIL import Image

def cuenta_bancaria():
    intentos = 5
    monto = 5000
    montos_limites = [200, 100, 500, 800, 1000, 1200, 2500, 3000]

    while intentos > 0:
       usuario = input("ingrese su nombre de usuario: ")
       contraseña = int(input("ingrese su numero de cuenta: "))

       if contraseña == 220903:
            print("Bienvenido " + str(usuario))
            respuesta = int(input("\n ¿desea retirar o depositar? (r = 0/d = 1): "))
            time.sleep(0.5)
            if respuesta == 1:
                monto2 = int(input("ingrese el monto a depositar: "))
                monto = monto + monto2
                person = int(input("numero de cuenta a depositar: "))
                print("cargando deposito...")
                time.sleep(1.8)
                print("monto depositado: " + "S/." + str(monto2))
                print("transferencia hecha a: " + str(person) )
                print("Deposito hecho!")
                montos_limites.append(monto)
                break
            elif respuesta == 0:
                print("saldo actual: " + str(monto))
                monto2 = int(input("ingrese el monto a retirar: "))
                print("cargando...")
                time.sleep(0.5)
                if monto2 > monto:
                   print("saldo insuficiente!")
                   return intentos > 0
                else:
                  monto -= monto2 
                  time.sleep(1.5)
                  print("monto retirado: " + str(monto2))
                  print("monto actual: "  + str(monto))
                  print("retiro exitoso!")
                break
            else:
                print("SYNTAXIS ERROR!")
                break
       else:
            print("Codigo Incorrecto!")
            monto = monto - 1
            print(f"tu cuenta actual es de: " + "S/. " + str(monto))
            if intentos <= 5:
                intentos = intentos - 1
                print("Te quedan solo " + str(intentos) + " intentos")
            if intentos <= 1:
                print("tu cuenta ha sido bloqueada")
                break
        
cuenta_bancaria()