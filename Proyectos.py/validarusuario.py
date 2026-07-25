class User:
    def __init__(self, nom, pwd):
        self.nom = nom 
        self.pwd = pwd

u1 = User("jose", "2209")
u2 = User("natalie", "321")

usuarios = [u1, u2]

n = input("ingrese su nombre de usuario: ")
p = input("ingrese su contrasena: ")

k = 0 

for i in range(len(usuarios)):
    if usuarios[i].nom == n and usuarios[i].pwd == p:
        print(usuarios[i].nom, "- Bienvenido a su cuenta ")
        k=1
        break 

if k == 0:
    print("intentalo de nuevo!")