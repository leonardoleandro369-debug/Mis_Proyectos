import datetime
current_date = datetime.date.today().strftime('%a-%m-%d')
current_date_lst = current_date.split('-')
bday_log = [
    ('leonardo', ('2003', '09', '22')),
    ('natalie', ('2000', '10', '24')),
] 
add = input("para agregar a mi cumpleanos escribir y:").strip().lower()

if add[:1] == 'y':
    new = input('agregar a mi cumpleanos en formato yyyy-mm-dd:')
    nombre = input("de quien es el cumpleanos? ")
    date = new.split('-')


    bday_log.append((nombre, tuple(date)))

for birthday in bday_log:
    if current_date_lst[1] == birthday[1][1] and current_date_lst[2] == birthday[1][2]:
        edad = int(current_date_lst[0]) - int(birthday[1][0])
        ordinal_suffix = {1: 'st', 2: 'nd', 3: 'rd', 11: 'th', 12: 'th', 13: 'th'}.get(edad % 10 if not 10 < edad <= 13 else edad % 14, 'th')
        print(f"es {birthday[0]} {edad}{ordinal_suffix} Birthday")
datetime











