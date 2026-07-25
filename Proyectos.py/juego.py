num1 = int(input("Ingrese un primer numero: "))
num2 = int(input("Ingrese un segundo numero: "))

operacion = input("ingrese un operador (+ - * /): ")

if num2 == 0 and operacion == "/":
    print("ERROR")

match operacion:
    case "+":
        res = num1 + num2
    case "-":
        res = num1 - num2 
    case "*":
        res = num1 * num2
    case "/":
        res = num1 / num2

print(f"{num1} {operacion} {num2} = {res}")


