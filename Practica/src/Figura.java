public class Figura {
    protected String color;

    //Constructor
    public Figura(String color) {
        this.color = color;
    }

    //Metodos1
    double double calcularArea(){
        System.out.println("Estoy calculado area");


    }
    //Metodo2
    double double calcularPerimetro(){
        System.out.println("Estoy caulculado perimetro");


    }
    //Metodo3
    public double mostrarColor(){
        System.out.println("color" + this.color);
    }
}
