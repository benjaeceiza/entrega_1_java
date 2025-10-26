import java.sql.Date;

public class App {
    public static void main(String[] args) throws Exception {

        // Declaracion de todos los miembros de la universidad
        Materia m1 = new Materia("Matematica", null, 10);
        Materia m2 = new Materia("Lengua", null, 8);
        Materia m3 = new Materia("Naturales", null, 7);

        Materia[] materia1 = { m1, m2 };
        Materia[] materia2 = { m1, m2, m3 };

        Persona p1 = new Persona("RAul", "Gomez", 22, "44472221");

        Estudiante e1 = new Estudiante("Lautaro", "Perez", 18, "45384234", "Ingenieria en sistemas", 9, materia1);
        Estudiante e3 = new Estudiante("Lucia", "Zapata", 20, "451223112", "Medicina", 8, materia2);
        Estudiante e2 = new Estudiante("Martina", "Sosa", 20, "451221112", "Medicina", 8, materia2);
        Estudiante e4 = new Estudiante("Diego", "Alvarez", 20, "451221212", "Programacion", 8, materia1);
        Estudiante[] estudiantes = { e1, e2, e3, e4 };

        Profesor profe1 = new Profesor("Ricardo", "Gil", 30, "37232832", "Ciencias Exactas", 2, m1);
        Profesor profe2 = new Profesor("Susana", "Gimenez", 40, "35003202", "Letrado", 5, m2);
        Profesor profe3 = new Profesor("Sergio", "Lopez", 30, "23231231", "Ciencias", 2, m3);

        Personal personal1 = new Personal("Martha", "Suarez", 55, "213451232", "Cocina", "Cocinera", new Date(0));
        Personal personal2 = new Personal("Enzo", "Fernandez", 25, "425343122", "Limpieza", "Conserje", new Date(0));

        Universidad universidad = new Universidad();

        // POLIMORFISMO
        // agregamos a la lista miembros universidad
        universidad.agregarMiembro(e1);
        universidad.agregarMiembro(e2);
        universidad.agregarMiembro(profe1);
        universidad.agregarMiembro(profe2);
        universidad.agregarMiembro(profe3);
        universidad.agregarMiembro(personal1);
        universidad.agregarMiembro(personal2);

        // LISTAMOS LOS MIEBROS DE LA UNIVERSIDAD
        universidad.listarMiembros();

        // PARTE 2
        // PROMEDIO RECURSIVO
        System.out.println("-------------------------------------------");
        System.out.println("El Promedio es: " + e1.calcularPromedioRecursivo(materia1, 0));

        // PROMEDIO ITERATIVO
        System.out.println("-------------------------------------------");
        System.out.println("El Promedio es: " + e2.calcularPromedioIterativo(materia2));

        // CANTIDAD ALUMNOS RECURSIVO
        System.out.println("-------------------------------------------");
        System.out.println("Cantidad alumnos recursivo: " + e1.contarEstudiantesRecursivo(estudiantes, "Medicina", 0));

        // CANTIDAD ALUMNOS ITERATIVO
        System.out.println("-------------------------------------------");
        System.out.println(
                "Cantidad alumnos iterativo: " + e1.contarEstudiantesIterativo(estudiantes, "Ingenieria en sistemas"));

        // BUSCAR ALUMNO POR DOCUMENTO RECURSIVO
        System.out.println("-------------------------------------------");

        Estudiante encontrado1 = e1.buscarEstudianteRecursivo(estudiantes, "45384234", 0);

        if (encontrado1 != null) {

            System.out.println(
                    "Alumno Econtrado: " + encontrado1.getNombre() + " - Documento: " + encontrado1.getDocumento());
        } else {
            System.out.println("Alumno no encontrado");
        }

        // BUSCAR ALUMNO POR DOCUMENTO ITERATIVO
        Estudiante encontrado2 = e1.buscarEstudianteIterativo(estudiantes, "451223112");
        System.out.println("-------------------------------------------");
        if (encontrado1 != null) {

            System.out.println(
                    "Alumno Econtrado: " + encontrado2.getNombre() + " - Documento: " + encontrado2.getDocumento());
        } else {
            System.out.println("Alumno no encontrado");
        }
        // ORDENAR ALUNMNOS POR APELLIDO

        Estudiante[] estudiantesOrdenados = e1.ordenarEstudiantesPorApellido(estudiantes);
        System.out.println("-------------------------------------------");
        System.out.println("Alumnos ordenados:");
        for (Estudiante e : estudiantesOrdenados) {
            System.out.println(e.getApellido() + " - " + e.getNombre());
        }

        // BUSQUEDA BINARIA
         System.out.println("-------------------------------------------");
        System.out.println("BUSQUEDA BINARIA:");
        int indice = e1.busquedaBinariaEstudiantes(estudiantesOrdenados, "Alvarez");

        if (indice != -1) {
            System.out.println("Estudiante encontrado: " + estudiantesOrdenados[indice]);
        } else {
            System.out.println("Estudiante no encontrado");
        }

    }
}
