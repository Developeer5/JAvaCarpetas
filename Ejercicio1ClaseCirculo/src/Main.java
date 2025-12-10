//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    IO.println("Circulo");

    //Creando 2 objetos de circulo
    circulo circulo1 = new circulo(4.3);
    circulo circulo2 = new circulo(9.4);


    //Resultado
    IO.println("El Radio: " + circulo1.radio);
    IO.println("El Área: " + circulo1.calcularArea());
    IO.println("Su perimetro: " + circulo1.calcularPerimetro());


    //Segundo circulo
    IO.println(("El radio: " + circulo2.radio));
    IO.println("El Área: " + circulo2.calcularArea());
    IO.println(("Su perimetro: " + circulo2.calcularPerimetro()));

}
