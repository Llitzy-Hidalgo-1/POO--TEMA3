public class Main {
    public static void main(String[] args) {
        Vehiculo a;
        a = new Acelerar();
        a.sound();

        a = new Coche();
        a.sound();

        a = new Clauso();
        a.sound();
    }
}
