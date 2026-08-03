let productos = [];


async function cargarProductos(){

    const respuesta = await fetch("./data/Productos.json");

    productos = await respuesta.json();


    const parametros = new URLSearchParams(window.location.search);

    const categoriaSeleccionada = parametros.get("categoria");


    document.getElementById("titulo-categoria").textContent =
    categoriaSeleccionada;


    const filtrados = productos.filter(producto =>
        producto.categoria === categoriaSeleccionada
    );


    mostrarProductos(filtrados);

}


function mostrarProductos(lista){

    const contenedor =
    document.getElementById("contenedor-productos");


    contenedor.innerHTML = "";


    lista.forEach(producto => {

        contenedor.innerHTML += `

        <div class="card">

            <img src="${producto.imagen}">

            <h3>${producto.nombre}</h3>

            <p>${producto.descripcion}</p>

            <p>S/. ${producto.precio}</p>

            <div class="boton-comprar">
            <button class="btn-comprar" onclick="agregarAlCarritoPorId(${producto.id})">COMPRAR</button>
            
            <button class="btn-añadir" onclick="window.location.href='detalle.html?id=${producto.id}'">Añadir</button>

            <button class="btn-detalles" onclick="window.location.href='detalle.html?id=${producto.id}'">Detalles</button>

        </div>

        `;

    });

}

function verDetalle(id) {

    window.location.href = `detalle.html?id=${id}`;
}

cargarProductos();

function agregarAlCarritoPorId(id) {

    const producto = productos.find(p => p.id === id);
    if (producto) {
        agregarAlCarrito(producto);
    }
}