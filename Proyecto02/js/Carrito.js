
function agregarAlCarrito(producto) {
    console.log("Se ejecuto agregarAlCarrito");
    console.log(producto);
    let carrito = JSON.parse(localStorage.getItem("carrito")) || [];
    carrito.push(producto);
    localStorage.setItem("carrito", JSON.stringify(carrito));
    actualizarCarrito();
    alert("Producto agregado al carrito");
}

function actualizarCarrito() {
    let carrito = JSON.parse(localStorage.getItem("carrito")) || []; 
    document.getElementById("contador-carrito").textContent = carrito.length;
}

document.addEventListener("DOMContentLoaded", () => {
    actualizarCarrito();
    if(document.getElementById("contenedor-carrito")) {
        mostrarCarrito();
    }
});

function mostrarCarrito() {
    let carrito = JSON.parse(localStorage.getItem("carrito")) || [];

    let contenedorCarrito = document.getElementById("contenedor-carrito");

    if(!contenedorCarrito) {
        return;
    }

    let total = 0;

    contenedorCarrito.innerHTML = "";

    if(carrito.length === 0) {
        contenedorCarrito.innerHTML = "<p>El carrito está vacío</p>";
        document.getElementById("total-carrito").textContent = "Total: S/. 0";
        return;
    } 
    carrito.forEach(producto => {
        total += producto.precio;
        contenedorCarrito.innerHTML += `
            <div class="item-carrito">
                <img src="${producto.imagen}" width="60px">
                <div>
                <h3>${producto.nombre}</h3>
                <p>Precio: S/. ${producto.precio}</p>
                <button class="btn-eliminar" onclick="eliminarDelCarrito(${producto.id})">Eliminar</button>
                </div>
            </div>
        `;
    });
    document.getElementById("total-carrito").textContent = `Total: S/. ${total}`;
}

function eliminarDelCarrito(id) {
    let carrito = JSON.parse(localStorage.getItem("carrito")) || [];
    const index = carrito.findIndex(producto => producto.id === id);
    if (index !== -1) {
        carrito.splice(index, 1);
        localStorage.setItem("carrito", JSON.stringify(carrito));
        mostrarCarrito();
    }
}

const botonVaciarCarrito = document.getElementById("vaciar-carrito");

if(botonVaciarCarrito) {
    botonVaciarCarrito.addEventListener("click", () => {
        localStorage.removeItem("carrito");
        mostrarCarrito();
    });

}