public class Main {
    public static void main(String[] args) {
        Animals a;
        a = new Gato();
        a.sound();

        a = new Perro();
        a.sound();

        a = new Vaca();
        a.sound();
    }
}
