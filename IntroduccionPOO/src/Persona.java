public class Persona {
    //atributos o propiedades
    String apellidos, nombres;
    int edad;
    //Los contructores tiene el mismo nombre que la clases
    //Constructors persona
    Persona(){
        apellidos = "";
        nombres = "";
        edad = 0;
    }

    //Constructor con parámetros
    Persona(String apellidos, String nombres, int edad){
        this.apellidos = apellidos;
        this.nombres = nombres;
        this. edad = edad;
    }



    //metodos
    public void Saludar(){
        IO.println("Buenos días" + nombres + " " + apellidos);
    }
    public Boolean PuedeSufragar(){
        if(edad >= 18)
            return true;
        else return false;
    }
}

