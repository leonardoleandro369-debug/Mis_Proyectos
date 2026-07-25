intentos = int(input("ingrese el numero de intentos: "))

usuario = input("ingrese el nombre de usuario: ")

contrasena = input("ingrese la contrasena: ")

if usuario == "leo123" and contrasena == "2209" or intentos >= 3:
    print(f"Bienvenido! {usuario} ")
else:
    print("ERROR, intentelo otra vez")







