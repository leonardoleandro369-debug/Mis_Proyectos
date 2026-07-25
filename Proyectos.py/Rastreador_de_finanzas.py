class gastos_primarios:
    def __init__(self, nombre, monto, categoria):
        self.nombre = nombre
        self.monto = monto
        self.categoria = categoria

class Administrador_de_Finanzas:
    def __init__(self):
        self.gastos = []

    def agregar_gastos(self, nombre, monto, categoria):
        gasto = gastos_primarios(nombre, monto, categoria)
        self.gastos.append(gasto)

    def suma_total(self):
        total_gastos = sum(gasto.monto for gasto in self.gastos )
        return total_gastos
    
    def lista_gastos(self):
        for gasto in self.gastos:
            print(f"nombre: {gasto.nombre} monto: {gasto.monto} Categoria: {gasto.categoria}")

if __name__ == "__main__":
    administrador_Finanzas = Administrador_de_Finanzas()
    while True :
        print("Cuenta personal de finanzas (selecciona una opcion):")
        print(f"1.- agregar mas gastos ")
        print(f"2.- calcular los gastos totales")
        print(f"3.- añadir una lista de los gastos actuales")
        print(f"4.- Salir")
        opcion = int(input("elige solo 1 opcion para validar:  "))

        if opcion == 1:
            monto = float(input(f"agrega el monto nuevo: "))
            nombre = input("agregar el nombre de usuario: ")
            categoria = input("Categoria: ")
            administrador_Finanzas.agregar_gastos(nombre, monto, categoria)

        elif opcion == 2:
            total_gastos = administrador_Finanzas.suma_total()
            print(f"gasto total: {total_gastos}")

        elif opcion == 3:
            administrador_Finanzas.lista_gastos()
        elif opcion == 4:
            break



