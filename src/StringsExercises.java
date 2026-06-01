public class StringsExercises {
    public static void main(String[] args) {
        //concatena dos cadenas de texto

        String nombre = "Thomas";
        var apellido = new String("Montoya Magon");
        System.out.println(nombre + " " + apellido);

        //Muestra la longitud de una cadena de texto.

        int longitud = (nombre.length() + apellido.length());
        System.out.println("La longitud de la cadena es: " + longitud);

        //Muestra el primer y ultimo caracter de un String.

        System.out.println("Primer caracter: " + nombre.charAt(0) + " " + "Segundo Caracter: " + nombre.charAt(nombre.length() - 1));

        //Convierte a mayusculas y minusculas una cadena de texto

        System.out.println("Mayusculas: " + nombre.toUpperCase());
        System.out.println("Minusculas: " + nombre.toLowerCase());

        //Comprueba que una cadema de texto contiene una palabra

        System.out.println(nombre.contains("sisas"));

        //Formatea un string con un entero
        int edad = 20;
        System.out.println(String.format("Mi nombre es %s y mi edad es %d años", nombre, edad));

        var correo = "    tmon  toyama  gon11  @gma  il.com ";
        System.out.println(correo.trim());

        System.out.println(correo.replace(" ", "-"));

        var comprobar = nombre.equals(apellido);
        System.out.println(comprobar);

        var comprobar_longitud = nombre.length() == apellido.length();
        System.out.println(comprobar_longitud);








    }
}
