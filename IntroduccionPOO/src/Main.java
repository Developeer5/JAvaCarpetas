//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    IO.println("Primeros Pasos en POO");
    //Juan y Ana son instancias de la clase persona
    Persona juan = new Persona();
    Persona ana = new Persona();

    juan.apellidos="Arévalo Alcívar";
    juan.nombres="Juan Andrés";
    juan.edad=16;

    ana.apellidos = "Garcia Bautista";
    ana.nombres="Ana Belen";
    ana.edad=15;

    juan.Saludar();
    ana.Saludar();

    if(juan.PuedeSufragar())
        IO.println(juan.nombres + ", tienes " + juan.edad + " años por tanto ya puedes votar en el referendum");
    else
        System.out.printf("%s tienes %d años, por tanto no puedes votar en el referendum ", juan.nombres, juan.edad);

    Persona pepe = new Persona("Plata Pérez", "Carlos", 33);
    IO.println();
    pepe.Saludar();

    //Llamada al constructor por defecto
    Estudiante2 rosse = new Estudiante2(18);

    //LLamada al constructor de ape, nom, edad
    Estudiante2 marco = new Estudiante2("Acevedo", "Marco", 23);

    //Llamada al constructor con todos los parámetros
    Estudiante2 pedro = new Estudiante2("Plata", "Pedro", 30,"masculino","tecnología desarrollo de software");

    rosse.apellidos = "Delgado";
    rosse.nombres = "Rosse";
    rosse.setCarrera("Tecnología en Desarrollo de SOftware");
    rosse.setGenero("Femenino");

    //impresion de datos rosse
    rosse.Imprimir();
    //IO.println("Apellidos: " + rosse.apellidos);
    //IO.println("Nombres: " + rosse.nombres);
    //IO.println("Carrera: " + rosse.getCarrera());
    //IO.println("Genero: " + rosse.getGenero());

    //Impresión de datos de marco
    //marco.setCarrera("Hotelería y Turismo");
    //marco.setGenero("Masculino");
    //IO.println();
    //IO.println("Apellidos: " + marco.apellidos);
    //IO.println("Nombres: " + marco.nombres);
    //IO.println("Carrera: " + marco.getCarrera());
   // IO.println("Genero: " + marco.getGenero());

    //Impresión de datos de pedro
    pedro.Imprimir();
    IO.println("\nUsando el metodo toString");
    IO.println(pedro.toString());
    //IO.println();//
    //IO.println("Apellidos: " + pedro.apellidos);
    //IO.println("Nombres: " +pedro.nombres);
    //IO.println("Carrera: " +pedro.getCarrera());
    //IO.println("Genero: " + pedro.getGenero());
}



