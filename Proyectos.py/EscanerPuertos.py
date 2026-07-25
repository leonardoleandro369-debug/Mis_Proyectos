import socket

ip = input("ingrese la direccion IP: ")

for puerto in range(1, 65535):
    sock = socket.socket(socket.AF_INET, socket.SOCK_STREAM)

    sock.settimeout(0.3)

    result = sock.connect_ex((ip, puerto))

    if result == 0:
        print("puerto abierto: ",  puerto)
        sock.close()
    else:
        print("puerto cerrado: ", puerto)
