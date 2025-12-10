public class vehiculo {
    //Atributos
    private String motor;
    private String marca;
    private int velocidad;
    private String color;
    private int ano;


    //constructores 1
    public vehiculo(String motor, String marca, int velocidad, String color, int ano){
        this.motor = motor;
        this.marca = marca;
        this.velocidad = velocidad;
        this.color = color;
        this.ano = ano;
    }
    //Contructor2
    public vehiculo(String motor, String marca){
        this.motor = motor;
        this.marca = marca;
        this.velocidad = 0;
        this.color = "No tiene color";
        this.ano = 0;
    }

    //Meetodos
    public void Arrancar(){IO.println("El carro arrancó correctamente.");}
    public void acelerar(){IO.println("Acelerando el vehiculo");};
    public void Frenar(){IO.println("Frenando el carro");}
    public void Apagar(){IO.println("Apagando el carro");}

    //ToString
    @Override
    public String toString() {
        return "vehiculo{" +
                "motor='" + motor + '\'' +
                ", marca='" + marca + '\'' +
                ", velocidad=" + velocidad +
                ", color='" + color + '\'' +
                ", ano=" + ano +
                '}';
    }
}
