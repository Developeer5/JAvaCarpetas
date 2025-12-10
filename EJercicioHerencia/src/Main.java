import empleado.Empleado;
import empleado.Gerente;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    IO.println(String.format("Ejercicio de herencia en JAVA"));
    Empleado andres = new Empleado("Andres Arana", 1239.67);
    andres.mostrarDatos();

    Gerente ana = new Gerente("Ana de la Cruz", 2000.35, "Talento Humano");
    ana.mostrarDatos();



}


