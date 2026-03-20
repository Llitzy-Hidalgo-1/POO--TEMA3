public class Main {
    public static void main(String[] args) {
        Empleado empleado = new Empleado("Francisco ", 20000);
        Programador programador = new Programador("Javier", 500000, "Java");
        System.out.println("Empleado");
        System.out.println("Empleado:");
        System.out.println("Nombre:" + empleado.getNombre());
        System.out.println("Salario" + empleado.getSalario());
        System.out.println("\nProgramador:");
        System.out.println("Nombre:" + programador.getNombre());
        System.out.println("Salario" + programador.getSalario());
        System.out.println("Lenguaje de programacion:" + programador.getLenguajeprogramacion());

    }
}
