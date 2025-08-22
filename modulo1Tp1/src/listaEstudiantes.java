import java.util.ArrayList;
import java.util.List;

public class listaEstudiantes {
    public ArrayList<Estudiante> lista;

    public listaEstudiantes() {
        this.lista = new ArrayList<>();
    }
    public void agregarEstudiante(Estudiante estudiante){
        lista.add(estudiante);
    }
    public void mostrarLista(){

        for (Estudiante estudiante: lista){
            System.out.println(estudiante);
        }
    }

    @Override
    public String toString() {
        return "listaEstudiantes{" +
                "lista=" + lista +
                '}';
    }
}
