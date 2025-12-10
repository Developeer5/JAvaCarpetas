//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Figura[] figuras = {

            new Circulo("Rojo", 3.5),

            new Rectangulo("Verde", 4, 6),

            new Triangulo("Azul", 3, 4, 5)

    };

    for (Figura f : figuras) {

        f.mostrarColor();

        System.out.println("area: " + f.calcularArea());

        System.out.println("perimetro: " + f.calcularPerimetro());

    }


}
