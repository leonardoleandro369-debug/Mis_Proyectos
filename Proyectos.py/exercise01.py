def cuenta_bancaria(cuenta):
    nombre = "leonardo"
    print(f"Bienvenido {nombre}")
    while True:
        cuenta = int(input("ingrese su contraseña de usuario:"))
        if cuenta == 5500:
            print("ACCESO AUTORIZADO!")
            break
        else:
            print("ACCESO DENEGADO!")

cuenta_bancaria('cuenta')