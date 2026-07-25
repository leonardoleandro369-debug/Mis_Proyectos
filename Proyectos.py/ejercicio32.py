def contar_letras(texto):
    conteo = {}
    for n in texto:
        if n.isalpha():
            n = n.lower()
            if n in conteo:
                conteo[n] += 1
            else:
                conteo[n] = 1
    return conteo
print(contar_letras("hola me llamo leonardo"))

