package conditions;

public class conditions {
    public static void main(String[] args) {

        //Establece la edad de un usuario y muetra si puede votar (mayor o igual a 18)

        int edad = 18;

        if (edad >= 18) {
            System.out.println("El edad es mayor a 18, puede votar");
        } else {
            System.out.println("El edad es menor de edad no puede votar");
        }

        //Establece dos numeros y muestra si el numero 1 es mayor, menor o igual al numero 2
        int numero1 = 7;
        int numero2 = 5;

        if (numero1 > numero2) {
            System.out.println("El numero " + numero1 + " es mayor que el numero " + numero2);
        } else if (numero1 < numero2) {
            System.out.println("El numero " + numero2 + " es mayor que el numero " + numero1);
        }else {
            System.out.println("Los numeros son iguales");
        }

        //Dado un numero verifica si es posituivo, negativo o cero.

        int numero = 0;

        if (numero > 0) {
            System.out.println("El numero " + numero + " es positivo");
        } else if (numero < 0) {
            System.out.println("El numero " + numero + " es negativo");
        }else {
            System.out.println("El numero es cero");
        }

        //Crea un programa que diga si un numero es par o impar iksjd

        int num = 3;

        if (num % 2 == 0) {
            System.out.println("El numero " + num + " es par");
        }else {
            System.out.println("El numero " + num + " es impar");
        }




    }
}
