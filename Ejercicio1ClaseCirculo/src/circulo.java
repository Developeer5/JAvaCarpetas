public class circulo {
    //Atributos o propiedades
    double radio;

    //Creando el constructor
    circulo(double radio){
        this.radio = radio;
    }

    //Metodos
    public double calcularArea() {
        return Math.PI * radio * radio;

    }
    public double calcularPerimetro(){
        return 2 * Math.PI * radio;
    }
}
