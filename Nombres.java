import java.util.ArrayList;

public class Nombres {
        public static void main(String[] args) {

        ArrayList<String> nombres = new ArrayList<>();

        nombres.add("Ana");
        nombres.add("Luis");
        nombres.add("Pedro");
        nombres.add("Sofia");

        nombres.remove(2);

        System.out.println(nombres);
    }
}
