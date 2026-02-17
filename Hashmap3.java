import java.util.HashMap;
import java.util.Scanner;

public class Hashmap3 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        HashMap<Integer, String> productos = new HashMap<>();

        System.out.print("¿Cuántos productos desea ingresar? ");
        int n = scanner.nextInt();
        scanner.nextLine(); 

        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese el código del producto: ");
            int codigo = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Ingrese el nombre del producto: ");
            String nombre = scanner.nextLine();

            productos.put(codigo, nombre);
        }

        System.out.println("\nProductos registrados:");
        System.out.println(productos);

        scanner.close();
    }
}
