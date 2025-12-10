package empleado;

public class Gerente extends Empleado{
    private String departamento;

    //COnstructor

    public Gerente(String nombre, double salario, String departamento) {
        super(nombre, salario);
        this.departamento = departamento;
    }

    @Override
    public void mostrarDatos(){
        super.mostrarDatos();
        System.out.printf("\nEsta a cargo del departamento %s", this.departamento);
    }
}

