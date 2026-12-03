import java.util.ArrayList;

public class E {

    public static void main(String[] args) {

        ArrayList<Estudiante1> estudiantes = new ArrayList<>();

        estudiantes.add(new Estudiante1("Laura", Jornada.MANANA));
        estudiantes.add(new Estudiante1("Juan", Jornada.TARDE));
        estudiantes.add(new Estudiante1("Sofia", Jornada.TARDE));
        estudiantes.add(new Estudiante1("Pedro", Jornada.NOCHE));

        System.out.println("Estudiantes de la jornada TARDE:");

        for (Estudiante1 e : estudiantes) {
            if (e.jornada == Jornada.TARDE) {
                System.out.println(e.nombre);
            }
        }
    }
}
