# construye un algoritmo para validar la cuenta de un usuario
username = "LEO123"
password = "2209"

def validar_usuario(username, password):
    if username == "LEO123" and password == "2209":
        return True
    else:
        return False
    

##Funcion principal:
def main():
    print("Bienvenido al sistema de validacion de cuentas: ")
    while True:
        username = input("Introduce el nombre de usuario: ")
        password = input("Introduce una clave: ")

        if validar_usuario(username, password):
            print("Felicidades, has accedido a la cuenta: ", username)
            break 
        else: 
            print("Datos incorrectos. Intentalo de nuevo")

if __name__ == "__main__":
    main()

input("ingrese una variable numerica de 4 digitos para comprobar el acceso: ")
Repassword = 1234
if Repassword == 1234:
    print("COMPROBACION ACEPTADA, BIENVENIDO")
else:
    print("La contrasena de comprobacion es incorrecta, ingrese de nuevo")

