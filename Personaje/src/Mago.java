public class Mago extends  Personaje{
    private int puntosMana;

    public Mago(String nombre, int puntosVida, int puntosMana) {
        super(nombre, puntosVida);
        this.puntosMana = puntosMana;
    }

    @Override
    public void atacar() {
        System.out.println(nombre + " lanza una bola de fuego usando " + puntosMana + " de maná.");
    }

    public void curar() {
        System.out.println(nombre + " está recuperando sus puntos de vida con un hechizo.");
    }
}
