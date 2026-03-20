public class Main {
    public static void main(String[] args) {
        Estudiante alumno = new Estudiante("Carlos Ruiz", 20, "2024-ABC", 9.5);
        Profesor profe = new Profesor("Marta Gómez", 45, "Programación Java");

        System.out.println("--- DATOS DEL ESTUDIANTE ---");
        alumno.mostrarInfo();

        System.out.println("\n--- DATOS DEL PROFESOR ---");
        profe.mostrarInfo();
    }
}

