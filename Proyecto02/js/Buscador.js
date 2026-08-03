const buscador = document.getElementById("buscador");

buscador.addEventListener("keyup", filtrar);

async function filtrar() {
    const texto = buscador.value.toLowerCase();
    const respuesta = await fetch("data/productos.json");
    const productos = await respuesta.json();
    const resultado = productos.filter(producto => producto.nombre.toLowerCase().includes(texto));

    mostrarProductos(resultado);
}
