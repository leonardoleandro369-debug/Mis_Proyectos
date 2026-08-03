
        
let productos = [];
async function cargarProductos() {
    const respuesta = await fetch("./data/Productos.json");
    productos = await respuesta.json();
}

cargarProductos();


function mostrarProductos(listaProductos) {
    const contenedor = document.getElementById("contenedor-productos");

    contenedor.innerHTML = "";

    listaProductos.forEach(producto => {
        contenedor.innerHTML += `
            <div class="card">
                <img src="${producto.imagen}" alt ="${producto.nombre}">
                <h3>${producto.nombre}</h3>
                <p>S/. ${producto.precio}</p>
                <p>${producto.descripcion}</p>
            </div>
        `;

    });
}

const categorias = document.querySelectorAll(".categoria");

categorias.forEach(categoria => {

    categoria.addEventListener("click", () => {
        

        const tipo = categoria.dataset.categoria;
        console.log("Categoria seleccionada: ", tipo);

        window.location.href =  `Categorias.html?categoria=${tipo}`;


    });
});

