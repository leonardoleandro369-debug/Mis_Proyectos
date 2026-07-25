def es_palindromo(cadena):
    cadena = cadena.replace(" ", "").lower()
    return cadena == cadena[::-1]
print(es_palindromo("reconocer"))
print(es_palindromo("anita la tina"))