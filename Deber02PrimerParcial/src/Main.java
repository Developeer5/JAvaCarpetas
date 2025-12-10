//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    IO.println("Estudiante");
    //Juan y Ana son instancias de la clase persona
    Estudiante estudiante1 = new Estudiante("Jeremys Palacios", 20, 9);
    Estudiante estudiante2 = new Estudiante("Amelia Rodriguez", 17, 6);

    

    estudiante1.mostrarInformacion();
    estudiante2.mostrarInformacion();


    if(estudiante1.estaAprobado())
        IO.println(estudiante1.nombre + " está aprobado.\n");
    else
        IO.println(estudiante1.nombre + " no está aprobado.\n");


    if(estudiante2.estaAprobado())
        IO.println(estudiante2.nombre + " está aprobado.\n");
    else
        IO.println(estudiante2.nombre + " no está aprobado.\n");
}
