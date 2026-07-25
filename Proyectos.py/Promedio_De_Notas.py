import time

class alumno1:
     def __init__(self, alumno, espacio, calificado, orden):
          self.alumno = alumno
          self.espacio = espacio
          self.calificado = calificado
          self.orden = orden

class promedio:
     def __init__(self, alumnos):
          self.alumnos = alumnos
          self.nota = []
     def sacar_promedios(self, promedios):
          self.nota.append(promedios)

     def total(self):
          return sum(p.calculo() for p in self.calificado)

     def promedio_de_notas(self, alumnos):
           alumnos = input("ingrese su nombre completo: ")
           apellido = input("escriba su apellido: ")
           PC1 = float(input("ingrese su nota de la PC1: "))
           PC2 = float(input("ingrese su nota de la PC2: "))
           PC3 = float(input("ingrese su nota de la PC3: "))
           PF = float(input("ingrese su nota del examen final: "))
           self.nota.clear()
           self.sacar_promedios(alumno1("Practica 01:",    "|", PC1, 1))
           self.sacar_promedios(alumno1("Practica 02:",    "|", PC2, 2))
           self.sacar_promedios(alumno1("Practica 03:",    "|", PC3, 3))
           self.sacar_promedios(alumno1("Examen Fi:  ",   "|",  PF, 4))    
           notas = [PC1, PC2, PC3]
           notas.append(PF)
           
           while True:
               if PC1 >= 11 and PC2 >= 11 and PC3 >= 11 and PF >= 12:
                   promedio = (PC1 + PC2 + PC3 + PF)/4
                   print("procesando datos...")
                   time.sleep(1.5)
                   print("Calculando promedio...")
                   time.sleep(1.7)
                   print("----------- REPORTE DE NOTAS -----------\n")
                   print(f"Alumno: {self.alumnos}\n")
                   print("========================================\n")
                   print("PRACTICAS        NOTAS")
                   for p in self.nota:
                        print(f"{p.alumno} {p.espacio} - {p.calificado}")
                   print("------------\n")
                   print("Promedio Final: " + str(promedio))
                   print("=============\n")
                   print("el estudiante " + str(alumnos) + " " + str(apellido)  + " aprobo!")
                   break
               else:
                   promedio = (PC1 + PC2 + PC3 + PF)/4
                   print("Procesando datos...")
                   time.sleep(1.5)
                   print("Calculando promedio...")
                   time.sleep(1.7)
                   print("----------- REPORTE DE NOTAS -----------\n")
                   print(f"Alumno: {self.alumnos}\n")
                   print("========================================\n")
                   print("PRACTICAS        NOTAS")
                   for p in self.nota:
                        print(f"{p.alumno} {p.espacio} - {p.calificado}")
                   print("------------\n")
                   print("Promedio Final: " + str(promedio))
                   print("==============\n")
                   print("el estudiante " + str(alumnos) + " " + str(apellido) + " desaprobo")
                   break
self = promedio("Leonardo Leandro")
self.promedio_de_notas(alumno1)

            
