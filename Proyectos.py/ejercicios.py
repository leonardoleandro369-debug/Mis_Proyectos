num1 = int(input("Ingrese el numero 1: "))
num2 = int(input("Ingrese el numero 2: "))

operacion = input("Ingrese una operacion: + - * /: ")

match operacion:
    case "+":
        res = num1+num2
    case "-":
        res = num1-num2
    case "*":
        res = num1*num2 
    case "/":
        res = num1/num2

print(f"el resultado es: {num1} {operacion} {num2} = {res} ")






