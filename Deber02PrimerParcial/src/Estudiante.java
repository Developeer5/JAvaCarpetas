public class Estudiante {
    //Atributos o propiedades
    String nombre;
    int edad;
    double promedio;

    //Constructor de Estudiante con parametros
    Estudiante(String nombre, int edad, int promedio){
        this.nombre = nombre;
        this.edad = edad;
        this.promedio = promedio;
    }

    //Metodos
    public void mostrarInformacion() { IO.println("Datos del Estudiante: " + nombre + " " + edad + " " + promedio ); }
    public boolean estaAprobado (){
        if (promedio >= 7)
            return true;
        else return false;
    }




}
