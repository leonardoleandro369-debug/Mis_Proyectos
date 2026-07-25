from translate import Translator
from requests.exceptions import RequestException

IDIOMAS = {1: "español", 
           2: "ingles", 
           3: "ruso", 
           4: "chino", 
           5: "japones",
           }

def obtener_objetivo_input():
    return input("presiona ENTER para traducir el idioma del texto (o 'exit' para salir): ")

def display_idiomas():
    print("idiomas disponibles: ")
    for index, idioma in IDIOMAS.items():
        print(f"{index}), {idioma.capitalize()}")

def obtener_usar_idiomas():
    while True:
        try:
            selected_lang = int(input("elegir un idioma objetivo: "))
            if selected_lang not in IDIOMAS:
                raise ValueError("Opcion invalida elegida")
            return IDIOMAS[selected_lang]
        except ValueError:
            print("entrada erronea, dar una opcion numerica nuevamente")

def traducir_texto(usar_input, objetivo_idiomas):
    try:
        traductor = Translator(to_lang = objetivo_idiomas)
        translation = traductor.translate(usar_input)
        print(f"Texto traducido ({objetivo_idiomas}): {translation}")
    except RequestException as e:
        print(f"Traduccion erronea. Request Error {str(e)}")
    except Exception as e:
        print(f"traduccion equivocada con error {str(e)}")

def main():
    while True:
        usar_input = obtener_objetivo_input()

        if usar_input.lower() == "exit":
            print("saliendo del programa...")
            break

        display_idiomas()
        objetivo_idiomas = obtener_usar_idiomas()

        traducir_texto(usar_input, objetivo_idiomas)

if __name__ == "__main__":
    main()







