public class Main {

    public static void main(String[] args) {

        Curso curso = new Curso("Programación");

        curso.estudiantes.add(new Estudiante("Laura"));
        curso.estudiantes.add(new Estudiante("Juan"));
        curso.estudiantes.add(new Estudiante("Valentina"));

        for (Estudiante e : curso.estudiantes) {
            System.out.println(e.nombre);
        }
    }
}
