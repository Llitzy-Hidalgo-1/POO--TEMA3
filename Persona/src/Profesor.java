public class Profesor extends  Persona{
    private String asignatura;

    public Profesor(String nombre, int edad, String asignatura) {
        super(nombre, edad);
        this.asignatura = asignatura;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Asignatura: " + asignatura);
    }
}

