public class Television extends  Producto{
    private int pulgadas;

    public Television(String marca, double precio, int pulgadas) {
        super(marca, precio);
        this.pulgadas = pulgadas;
    }

    @Override
    public void mostrarDetalles() {
        super.mostrarDetalles();
        System.out.println(" | Tamaño: " + pulgadas + " pulgadas");
    }
}
