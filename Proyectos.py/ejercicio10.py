def personas_ordenadas(lista_personas):
    return sorted(lista_personas, key=lambda persona: persona['edad'])
diccionario = [{'nombre': "peter", 'edad':25}, 
               {'nombre': "andrea", 'edad': 18}, 
               {'nombre': "leonardo", 'edad':20}, 
               {'nombre': "wade", 'edad':34}]

orden = personas_ordenadas(diccionario)
print(orden)






