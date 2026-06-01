public class Strings
{
    public static void main(String[] args)
    {
        String nombre = "Thomas";
        String apellido = new String("Montoya Magon");
        System.out.println(nombre + " " + apellido);

        for (int i = 0; i < nombre.length(); i++)
        {
            System.out.println(nombre.charAt(i));
        }

        System.out.println(nombre.substring(0,6));

        
    }
}
