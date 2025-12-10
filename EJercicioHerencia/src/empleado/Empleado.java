package empleado;

public class Empleado {
    //atributos protegidos
    protected String nombre;
    protected double salario;

    //Contructor parametrizado

    public Empleado(String nombre, double salario) {
        this.nombre = nombre;
        this.salario = salario;
    }

    //Metodo
    public void mostrarDatos()
    {
        System.out.printf("\nNombre del empleado %s", this.nombre);
        System.out.printf("\nSu salario es %.2f", this.salario);
    }
}
