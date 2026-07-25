alert("Welcome to my world!")

var password=220903
var password = prompt("Write the password: ")
while (password != 220903) {
    alert("Wrong answer, Write again")
    password = prompt("Write the password:")
}

alert("Correct answer, Click to Aceptar")

function Continuar() {
    const r1 = document.getElementById("mensaje01").value;
    const r2 = document.getElementById("mensaje02").value;
    const r3 = document.getElementById("mensaje03").value;

    if(r1 == "Justice" && r2 == "42" && r3 == "nothing") {
        document.getElementById("viruzpopup").showModal();
    } else {
        alert("Respuesta incorrecta, vuelve a intentarlo")
    }


    function CerrarVentana() {
        document.getElementById("viruzpopup").close();
    }
}

