import java.util.ArrayList;

public class Main { public static void main(String[] args) {
    System.out.println("Bienvenido al gestor de tareas");
    ArrayList<Task> listaTareas = new ArrayList<Task>();
    }
    public void eliminar(ArrayList<String> listaTareas){
        listaTareas.removeFirst();
    }
}