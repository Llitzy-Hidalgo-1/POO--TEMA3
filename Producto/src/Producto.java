public class Producto {
    protected String marca;
    protected double precio;

    public Producto(String marca, double precio) {
        this.marca = marca;
        this.precio = precio;
    }

    public void mostrarDetalles() {
        System.out.print("Marca: " + marca + " | Precio: $" + precio);
    }
}


