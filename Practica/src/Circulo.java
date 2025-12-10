public class Circulo extends Figura{
    double radio;

    //Constructor

    public Circulo(String color, double radio) {
        super(color);
        this.radio = radio;
    }
    @Override
    public void calcularArea(){
        double area = Math.PI * radio * radio;
        System.out.println("Su Area es: " + area);
    }

    public void calcularPerimetro(){
        double perimetro = 2 * Math.PI * radio;
        System.out.println("Su perimetro es: " + perimetro);
    }
}
