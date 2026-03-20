public class Main {
    public static void main(String[] args) {
        Guerrero g1 = new Guerrero("Ragnar", 150, "Espada de Hierro");
        Mago m1 = new Mago("Gandalf", 80, 200);

        System.out.println("--- TURNO DEL GUERRERO ---");
        g1.mostrarEstado();
        g1.atacar();
        g1.usarEscudo();

        System.out.println("\n--- TURNO DEL MAGO ---");
        m1.mostrarEstado();
        m1.atacar();
        m1.curar();
    }
}

