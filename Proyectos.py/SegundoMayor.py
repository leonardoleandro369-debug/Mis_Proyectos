def segundo_mayor(lista):
    if len(lista) < 2:
        raise ValueError("la lista debe contener al menos dos elementos")
    primer_mayor = segundo_mayor = float('-inf')
    for numero in lista:
        if numero > primer_mayor:
            segundo_mayor = primer_mayor
            primer_mayor = numero
        elif primer_mayor > numero > segundo_mayor:
            segundo_mayor = numero 

        if segundo_mayor == float('-inf'):
            raise ValueError("no hay un segundo numero mayor")
        return segundo_mayor
            


