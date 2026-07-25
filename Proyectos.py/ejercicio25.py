def tipo_triangulo(lado1, lado2, lado3):
    match lado1, lado2, lado3:
        case (a, b, c) if a == b == c:
            return "triangulo equilatero"
        case (a, b, c) if a == b or a == c or b == c:
            return "triangulo isosceles"
        case (a, b, c) if a != b and b != c and a != c:
            return "triangulo escaleno"
        case _:
            return "NO EXISTE!"

lado1 = int(input("ingrese el lado 1: "))
lado2 = int(input("ingrese el lado 2: "))
lado3 = int(input("ingrese el lado 3: "))
print(tipo_triangulo(lado1, lado2, lado3))