import java.util.ArrayList;
import java.util.List;

public class Universidad {

    List<MiembroUniversidad> miembros = new ArrayList<>();

    public void agregarMiembro(MiembroUniversidad miembro) {

        miembros.add(miembro);
    }

    public void listarMiembros() {

        for (MiembroUniversidad miembroUniversidad : miembros) {
          System.out.println(miembroUniversidad.toString());
        }
    }

    public MiembroUniversidad buscarPorRol(){
        
        MiembroUniversidad encontrado = null;

        return encontrado;
    }
}
