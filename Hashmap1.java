import java.util.HashMap;

public class Hashmap1 {

    public static void main(String[] args) {

        HashMap<Integer, String> estudiantes = new HashMap<>();

        estudiantes.put(1, "Juan");
        estudiantes.put(2, "Ana");
        estudiantes.put(3, "Carlos");

        System.out.println("Lista de estudiantes:");
        System.out.println(estudiantes);
    }
}
