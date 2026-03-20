public class Estudiante extends Persona {
    private String matricula;
    private double promedio;

    public Estudiante(String nombre, int edad, String matricula, double promedio) {
        super(nombre, edad); // Envía nombre y edad al constructor de Persona
        this.matricula = matricula;
        this.promedio = promedio;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo(); // Imprime lo del padre
        System.out.println("Matrícula: " + matricula + " | Promedio: " + promedio);
    }
}
