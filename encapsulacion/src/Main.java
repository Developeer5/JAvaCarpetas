//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    IO.println("Aquí se crea 3 objetos para probar el funcionameinto del vehiculo.");
    vehiculo vehi01 = new vehiculo("Boxer", "ford", 4,"Blanco",2023);
    vehiculo vehi02 = new vehiculo("CRDI", "Hyundai", 10,"Negro",2024);
    vehiculo vehi03 = new vehiculo("DOHC", "", 6,"Azul",2025);

    vehi01.Arrancar();
    vehi02.acelerar();
    vehi03.Frenar();

}
