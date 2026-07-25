def caja_fuerte(variable):
    nombre = "Leandro"
    print(f"Bienvenido Sr. {nombre} ")
    while True:
        variable = int(input("ingrese una clave de 6 digitos: "))
        if variable == 220903:
            print("CORRECTO, ACCESO AUTORIZADO!")
            break
        else:
            print("INCORRECTO, INTENTE OTRA VEZ")

caja_fuerte('variable')
         
    
