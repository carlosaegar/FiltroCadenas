import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FiltroCadenas {

    public static void main(String[] args) {
        List<String> palabras = new ArrayList<>(Arrays.asList(
                "Hola", "Carlos", "PROG", "Programación", "C", "ES", "Set"));

        palabras.removeIf(p -> p.length() < 4);

        System.out.println("Palabras filtradas (4 o más caracteres):");
        System.out.println(palabras);
    }
}
