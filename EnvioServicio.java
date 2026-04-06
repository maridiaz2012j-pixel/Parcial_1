package servicios;

import java.util.ArrayList;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import modelos.Envio;

public class EnvioServicio {

    private static ArrayList<Envio> lista = new ArrayList<>();

    public static void agregar(Envio e) {
        lista.add(e);
    }

    public static boolean eliminar(int index) {
        if(index >= 0 && index < lista.size()) {
            lista.remove(index);
            return true;
        }
        return false;
    }

    public static void mostrar(JTable tabla) {
        String[] columnas = {"Cliente", "Codigo", "Peso", "Distancia", "Costo"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);

        for(Envio e : lista) {
            modelo.addRow(e.toArray());
        }

        tabla.setModel(modelo);
    }
}