var opcion = true;


console.log(typeof opcion);

function funcion(){};
console.log(typeof funcion);

class persona{

    constructor(nombre, apellido) {

        this.nombre = nombre;
        this.apellido = apellido;

    }


}

console.log(typeof persona);

var x;
console.log(typeof x);

x = undefined;
console.log(typeof x);

var y = null;
console.log(typeof y);

var nombre = "nombre";

var apellido = "apellido";

var nombreCompleto = nombre + '' + apellido; 

console.log(nombreCompleto)

var x = nombre + (2 + 3);
console.log(x)