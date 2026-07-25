import subprocess


    
def obtener_perfiles_wifi():
    try:
        salida = subprocess.check_output(["netsh", "wlan", "show", "profiles"]).decode("utf-8", errors="ignore").split("\n")
        perfiles = []
        for linea in salida:
         if "All user in profile" in linea:
            try: 
             perfil = linea.split(":")[1].strip()
             perfiles.append(perfil)
            except IndexError:
             continue 
        return perfiles
    except subprocess.CalledProcessError:
        return []


def obtener_clave(perfil):
    try:
        salida = subprocess.check_output(["netsh", "wlan", "show", "profile", perfil, "key=clear"]).decode("utf-8", errors="ignore").split("\n")
        for linea in salida:
            if "Key Content" in linea:
                try:
                    return linea.split(":")[1].strip()
                except IndexError:
                    return ""
        return ""
    except subprocess.CalledProcessError:
        return ""

def main():
    perfiles = obtener_perfiles_wifi()
    for perfil in perfiles:
        clave = obtener_clave(perfil)
        print("{:<30}| {:<}".format(perfil, clave))
    input("Presiona Enter para salir...")

if __name__ == "__main__":
   main()