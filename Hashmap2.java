import java.util.HashMap;

public class Hashmap2 {

    public static void main(String[] args) {

        HashMap<String, String> materias = new HashMap<>();

        materias.put("PRO", "Programación");
        materias.put("MAT", "Matemáticas");
        materias.put("ING", "Inglés");

        System.out.println("Materia con código PRO: " + materias.get("PRO"));
    }
}
