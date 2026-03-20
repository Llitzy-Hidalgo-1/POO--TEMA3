public class Guerrero extends Personaje{
    private String tipoEspada;

    public Guerrero(String nombre, int puntosVida, String tipoEspada) {
        super(nombre, puntosVida); // Pasa los datos al padre
        this.tipoEspada = tipoEspada;
    }

    @Override
    public void atacar() {
        System.out.println(nombre + " corta con su " + tipoEspada + " causando gran daño físico.");
    }

    public void usarEscudo() {
        System.out.println(nombre + " ha bloqueado el ataque con su escudo.");
    }
}
