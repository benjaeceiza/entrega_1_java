public class Estudiante extends Persona implements MiembroUniversidad {

    private String carrera;
    private double promedio;
    private Materia[] materias;

    public Estudiante(String nombre, String apellido, int edad, String documento, String carrera, double promedio,
            Materia[] materias) {
        super(nombre, apellido, edad, documento);
        this.carrera = carrera;
        this.promedio = promedio;
        this.materias = materias;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    public void setPromedio(double promedio) {
        this.promedio = promedio;
    }

    public void setMaterias(Materia[] materias) {
        this.materias = materias;
    }

    public String getCarrera() {
        return carrera;
    }

    public double getPromedio() {
        return promedio;
    }

    public Materia[] getMaterias() {
        return materias;
    }

    @Override
    public String toString() {

        return "Estudiante - Nombre: " + getNombre() + " - Apellido: " + getApellido() + " - Documento: "
                + getDocumento();
    }

    @Override
    public void obtenerRol() {

        System.out.println("Estudiante");
    }

    @Override
    public void obtenerInformacionCompleta() {
        System.out.println("Estudiante - Nombre: " + getNombre() + " - Apellido: " + getApellido() + " - Documento: "
                + getDocumento() + " - Materias:\n");

        for (Materia materia : materias) {
            System.out.println(materia.getNombre() + " - Promedio: " + materia.getNota());
        }
    }

    // METODOS RECURSIVOS E ITERATIVOS

    // PROMEDIOS

    public static double calcularPromedioRecursivo(Materia[] materias, int indice) {

        if (indice == materias.length - 1) {
            return materias[indice].getNota();
        }

        double sumaRestante = calcularPromedioRecursivo(materias, indice + 1);
        double promedio = (materias[indice].getNota() + (sumaRestante * (materias.length - (indice + 1))))
                / (materias.length - indice);

        return promedio;
    }

    public double calcularPromedioIterativo(Materia[] materia) {
        double suma = 0;
        int contador = 0;

        for (Materia m : materia) {
            suma += m.getNota();
            contador++;
        }

        double promedio = suma / contador;

        return promedio;
    }

    // CANTIDAD ALUMNOS
    public static int contarEstudiantesRecursivo(Estudiante[] estudiantes, String carrera, int indice) {

        if (indice == estudiantes.length) {
            return 0;
        }

        if (estudiantes[indice].getCarrera().equalsIgnoreCase(carrera)) {
            return 1 + contarEstudiantesRecursivo(estudiantes, carrera, indice + 1);
        } else {
            return contarEstudiantesRecursivo(estudiantes, carrera, indice + 1);
        }
    }

    public static int contarEstudiantesIterativo(Estudiante[] estudiantes, String carrera) {
        int contador = 0;
        for (Estudiante e : estudiantes) {
            if (e.getCarrera().equalsIgnoreCase(carrera)) {
                contador++;
            }
        }
        return contador;
    }

    // BUSCAR POR DOCUMENTO

    public static Estudiante buscarEstudianteRecursivo(Estudiante[] estudiantes, String documento, int indice) {

        if (indice == estudiantes.length) {
            return null;
        }

        if (estudiantes[indice].getDocumento().equals(documento)) {
            return estudiantes[indice];
        }

        return buscarEstudianteRecursivo(estudiantes, documento, indice + 1);
    }

    public static Estudiante buscarEstudianteIterativo(Estudiante[] estudiantes, String documento) {
        for (Estudiante e : estudiantes) {
            if (e.getDocumento().equals(documento)) {
                return e;
            }
        }
        return null;
    }

    // ORDENAR ALUMNOS
   public Estudiante[] ordenarEstudiantesPorApellido(Estudiante[] estudiantes) {
    int n = estudiantes.length;

    for (int i = 0; i < n - 1; i++) {
        int indiceMinimo = i;

        for (int j = i + 1; j < n; j++) {
            if (estudiantes[j].getApellido().compareTo(estudiantes[indiceMinimo].getApellido()) < 0) {
                indiceMinimo = j;
            }
        }

        if (indiceMinimo != i) {
            Estudiante temp = estudiantes[i];
            estudiantes[i] = estudiantes[indiceMinimo];
            estudiantes[indiceMinimo] = temp;
        }
    }

    return estudiantes;
}
 

// BUSQUEDA BINARIA
public static int busquedaBinariaEstudiantes(Estudiante[] estudiantes, String apellido) {

    int izquierda = 0;
    int derecha = estudiantes.length - 1;

    while (izquierda <= derecha) {
        int medio = izquierda + (derecha - izquierda) / 2;
        String apellidoMedio = estudiantes[medio].getApellido();

        int comparacion = apellidoMedio.compareToIgnoreCase(apellido);

        if (comparacion == 0) {
            return medio; 
        } else if (comparacion < 0) {
            izquierda = medio + 1; 
        } else {
            derecha = medio - 1; 
        }
    }

    return -1; 
}


}