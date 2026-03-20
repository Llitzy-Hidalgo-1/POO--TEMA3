public class Main {
        public static void main(String[] args) {
            Smartphone celular = new Smartphone("Samsung", 800, 12);
            Television tele = new Television("LG", 1200, 65);

            System.out.println("--- PRODUCTO 1 ---");
            celular.mostrarDetalles();
            celular.tomarFoto(); // Solo el smartphone puede hacer esto

            System.out.println("\n--- PRODUCTO 2 ---");
            tele.mostrarDetalles();
        }
    }



