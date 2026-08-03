const Parametros = new URLSearchParams(window.location.search);
const idProducto = Number(Parametros.get("id"));
console.log("ID recibido:", idProducto);

fetch("./data/Productos.json")
    .then(response => response.json())
    .then(productos => {
        const producto = productos.find(p => Number(p.id) === idProducto);
        if (producto) {
            document.getElementById("imagen-producto").src = producto.imagen;
            document.getElementById("nombre-producto").textContent = producto.nombre;
            document.getElementById("descripcion-producto").textContent = producto.descripcion;
            document.getElementById("precio-producto").textContent = `S/. ${producto.precio}`;
            document.getElementById("especificaciones-producto").innerHTML = producto.Especificaciones.map(spec => `<li>${spec}</li>`).join("");
            document.getElementById("agregar-carrito").addEventListener("click", () => {
                console.log("Boton presionado");
                console.log(producto);
                agregarAlCarrito(producto);
            });
        } else {
            console.log("Producto no encontrado");
        }
    })

    .catch(error => console.log(error));

    