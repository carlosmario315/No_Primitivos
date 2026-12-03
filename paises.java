import java.util.HashMap;

public class paises {
    
    public static void main(String[] args) {
        HashMap<String, String> paises  = new HashMap<>();

        paises.put("Colombia", "Bogota");
        paises.put("Brasil", "Brasilia");
        paises.put("Ecuador", "Quito");
        paises.put("Argentina", "Buenos Aires");
        
            System.out.println("Capital de Colombia: " + paises.get("Colombia"));
    }
}
         
