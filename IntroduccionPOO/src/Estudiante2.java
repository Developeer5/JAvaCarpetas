public class Estudiante2 {
    //Modificadores de acceso en java:
    //public: Todas las calses pueden acceder a la informacion de ese objeto
    //private: Solo la propia clase puede acceder a la informacion de ese objeto
    //prptected

    public String  apellidos;
    public String nombres;
    private int edad;
    private String genero;
    private String carrera;

    /*Ejercicio con edad.
    La edad es de solo lectura y debe asignarse unicamente al momento de la creacion del objeto
    */


    //Constructor con todos los atributos
    public Estudiante2(String apellidos, String nombres, int edad, String genero, String carrera) {
        this.apellidos = apellidos;
        this.nombres = nombres;
        this.edad = edad;
        this.genero = genero;
        this.carrera = carrera;
    }

    //poner un contructor con apellidos, nombres y edad

    public Estudiante2(String apellidos, String nombres, int edad) {
        this.apellidos = apellidos;
        this.nombres = nombres;
        this.edad = edad;
    }

    //Constructor por defecto
    public Estudiante2(int edad) {
        this.apellidos = "";
        this.nombres = "";
        this.edad = edad;
        this.carrera = "";
        this.genero = "";
    }

    //Edad de solo letura, ya que solo he definido el metodo getter
    public int getEdad(){
        return edad;
    }

    //Getter: Devuelve el valor actual de un atributo
    public String getGenero(){
        return genero;
    }

    //Setter: Cambia o actualiza el valor atributo
    //this: hace referencia a la clase u objeto
    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getCarrera(){
            return carrera;}

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    //Metodo que devuelve todos los datos del objeto

    @Override
    public String toString() {
        return "Estudiante2{" +
                "apellidos='" + apellidos + '\'' +
                ", nombres='" + nombres + '\'' +
                ", edad=" + edad +
                ", genero='" + genero + '\'' +
                ", carrera='" + carrera + '\'' +
                '}';
    }

    //Metodo para imprimir todos los datos del objeto
    public void Imprimir(){
        IO.println();
        IO.println("Apellidos :" + this.apellidos);
        IO.println("Nombres   :" + this.nombres);
        IO.println("Carrera   :" + this.carrera);
        IO.println("Género    :" + this.genero);
        IO.println("Edad      :" + this.edad);

    }

}
