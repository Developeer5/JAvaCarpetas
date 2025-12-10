public class Rectangulo extends Figura{
    double base;
    double altura;

    //Constructor
    public Rectangulo(String color, double base, double altura) {
        super(color);
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double calcularArea(){
        double area = base * altura;
        System.out.println("Su area es: " + area);
    }

    public double calcularPerimetro(){
        double perimetro = 2 * (base + altura);
        System.out.println("Su perimetro es: " + perimetro);
    }
}

