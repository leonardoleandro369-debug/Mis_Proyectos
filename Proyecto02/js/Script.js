const menu = document.querySelector("nav ul");

const botonMenu = document.getElementById("menu");

if(botonMenu){
    botonMenu.addEventListener("click", ()=>{


    menu.classList.toggle("activo");

});
}

const btnComprar = document.getElementById("btn-comprar");


if(btnComprar){
    btnComprar.addEventListener("click", () => {
        window.location.href = "Productos.html";
    });
}
