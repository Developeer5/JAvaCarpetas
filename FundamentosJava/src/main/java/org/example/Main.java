package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        //Declaracion de Variables
        int edad = 20;
        double peso = 56.78;
        String nombre = "Jeremys Palacios";
        IO.println("Hola"+nombre+", tu edad es" + edad);

        //Declaracion un constante
        final double pi=3.1415;
        int radio=10;
        //Se iusa \n para salto de linea
        IO.println();
        IO.println("\nEl area del circulo es " + pi*radio*radio);


        var sexo = "masculino";
        var estatura = 175;
        IO.println("Tu sexo es "+ sexo + ", y tu estatura es "+ estatura);

        edad = 20;
        if (edad >= 18){
            IO.println("Eres mayor de edad");
        }else{
            IO.println("Eres menor de edad");
        }

        //Condicional con el operador ternario
        String mensaje = (edad >= 18) ? "Eres mayor de edad" : "Eres menor de edad";
        IO.println(mensaje);

        //Genere un numero aleatorio entre 1 y 5
        //Si el número es 1 se imprime "Uno", si es 2 se imprime "Dos", etc.

        int numero = (int) (Math.random() * 5) + 1;
        IO.print("El numero generado es " + numero);

        if (numero==1)
            IO.println("Uno");
        else if (numero==2)
            IO.println(" dos");
        else if (numero==3)
            IO.println(" tres");
        else if (numero==4)
            IO.println(" cuatro");
        else if (numero==5)
            IO.println(" cinco");
        else
            IO.println("Numero  fuera de rango");


        //Ejemplo bucle for
        for(int k=1; k<=10; k++){
            IO.println("El valor de k es " + k);
        }

        IO.println("\nLa TABLA DEL 5");
        for(int k=1; k<=10; k++){
            System.out.printf("\n5 x %d = %d", k, 5*k);
        }

        //Bucle for descendente
        //int j;
        //for(j=20; j>=10; j--){
        //    IO.println("El valor de j " + j);
        //}
        //Imprima los numeros desde el 30 al 0 con decrementos en 2 en 2
        //30, 28, 26
        int j;
        for(j=31; j>=0; j-=2){
            IO.println("El valor de j " + j);
        }

        int numero1 = (int) (Math.random() * 100) + 1;//Numero aleatrio 1 y 100
        int numero2 = (int) (Math.random() * 1000) + 1;//Numero aleatorio entre 1 y 1000
        int res = Sumar(numero1, numero2);
        //IO.println("EL resultado de la suma es: " + res);
        System.out.printf("El resultado de %d + %d es %d", numero1, numero2, res);
        Saludos("Jeremys");
        Saludos("Jesiel");
        Saludos("Palacios");

    }

    //FUNCIONES
    public static int Sumar(int n1, int n2){
        return n1+n2;
    }
    public static void Saludos(String nombre){
        System.out.printf("\nHola %s, bienvenido al lenguje JAVA", nombre);
    }
}

