import java.util.ArrayList;
import java.util.List;

public class main {public static void main (String[]args) {
listaEstudiantes a = new listaEstudiantes();


a.agregarEstudiante(new Estudiante("Juan", 20, "Ingeniería en Sistemas"));
a.agregarEstudiante(new Estudiante("Maria", 22, "Diseño Gráfico"));
a.agregarEstudiante(new Estudiante("Pedro", 21, "Medicina"));
a.mostrarLista();

}
}
