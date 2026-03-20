public class Smartphone  extends  Producto{
    private int ram;

    public Smartphone(String marca, double precio, int ram) {
        super(marca, precio);
        this.ram = ram;
    }

    @Override
    public void mostrarDetalles() {
        super.mostrarDetalles();
        System.out.println(" | RAM: " + ram + "GB");
    }

    // Método único de Smartphone
    public void tomarFoto() {
        System.out.println("El smartphone " + marca + " está tomando una foto...");
    }
}
