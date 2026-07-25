from cryptography.fernet import Fernet
llave = Fernet.generate_key()
f = Fernet(llave)
token = f.encrypt(b"un mensaje secreto, no puede ser visto por todos")

token 
b'...'
f.decrypt(token)
b'un mensaje secreto, no puede ser visto por todos!'
