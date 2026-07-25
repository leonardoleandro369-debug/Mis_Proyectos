#crea un algoritmo para generar una contrasena al azar:
import random 
import string 
#definimos los valores de la contrasena mediante caracteres:
def generar_contrasena(longitud):
    caracteres = string.ascii_letters + string.digits + string.punctuation
    contrasena = ''.join(random.choice(caracteres) for _ in range(longitud))
    return contrasena 

#pedimos al usuario que ingrese la cantidad de caracteres que quiere para su nueva contrasena
longitud = int(input("Ingrese la longitud deseada para la contrasena: "))
contrasena = generar_contrasena(longitud)
print(f"La contrasena generada es: {contrasena}")





















