public class Programador  extends  Empleado {
    private  String lenguajeprogramacion;

    public Programador(String nombre, double salario, String lenguajeprogramacion) {
        super(nombre, salario);
        this.lenguajeprogramacion = lenguajeprogramacion;
    }

    public String getLenguajeprogramacion() {
        return lenguajeprogramacion;
    }
}
