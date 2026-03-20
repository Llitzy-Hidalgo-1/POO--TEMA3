public class Personaje {
    protected String nombre;
    protected int puntosVida;

    public Personaje(String nombre, int puntosVida) {
        this.nombre = nombre;
        this.puntosVida = puntosVida;
    }

    public void atacar() {
        System.out.println(nombre + " lanza un ataque básico.");
    }

    public void mostrarEstado() {
        System.out.println("Personaje: " + nombre + " | Vida: " + puntosVida);
    }
}
