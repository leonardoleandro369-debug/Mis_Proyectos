from os import read
import cv
from pyzbar import pyzbar

def leer_codigo_de_barras(frame):
    barra = pyzbar.decode(frame)
    for barra in barra:
        x, y, z, w = barra.rect
        barra_info = barra.data.decode('utf-8')
        cv.rectangle(frame, (x, y, z), (x+z, y + w), (0, 255, 0), 2)

        font = cv.FONT_HERSHEY_DUPLEX
        cv.putText(frame, barra_info, (x + 6, y + 6), font, 2.0, (255, 255, 255), 1)
        with open("barra_result.txt", mode = 'w') as file:
            file.write("Reconocer codigo de barras: " + barra_info)
            
    return frame


def main():
    camara = cv.VideoCaptura(0)
    ret, frame = camara.read()
    while ret:
        ret, frame = camara.read()
        frame = read.barra(frame)
        cv.imshow('barra/QR code reader', frame)

        if cv.waitKey(1) & 0xFF == 27:
            break

    camara.release()
    cv.destroyAllWindows()
if __name__ == '__main__':
    main()




