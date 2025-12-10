public class Triangulo extends Figura{
    double lado1;
    double lado2;
    double lado3;

    //Constructor

    public Triangulo(String color, double lado1, double lado2, double lado3) {
        super(color);
        this.lado1 = lado1;
        this.lado2 = lado2;
        this.lado3 = lado3;
    }

    @Override
    public void calcularArea(){
        double s = (lado1 + lado2 + lado3) / 2;
        System.out.println("Su Area es: " + s);

    }

    public void calcularPerimetro(){
        double perimetro = lado1 + lado2 + lado3;
        System.out.println("Su perimetro es: " + perimetro);
    }
}

