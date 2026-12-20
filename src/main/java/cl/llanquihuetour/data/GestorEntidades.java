package cl.llanquihuetour.data;

import cl.llanquihuetour.model.*;

import java.util.ArrayList;
import java.util.List;

public class GestorEntidades {
    private ArrayList<Registrable> entidades;

    public GestorEntidades() {
        this.entidades = new ArrayList<>();
    }

    public void agregarTodos(List<Registrable> nuevos) {
        entidades.addAll(nuevos);
    }

    public void agregar(Registrable item) {
        this.entidades.add(item);
    }

    public String generarResumen() {
        StringBuilder sb = new StringBuilder("=== RESUMEN DE ENTIDADES ===\n");
        int cantGuias = 0;
        int cantVehiculos = 0;
        int cantColaboradores = 0;
        int cantClientes = 0;

        for (Registrable item : this.entidades) {
            sb.append(item.mostrarResumen()).append("\n");

            if (item instanceof Guia) {
                cantGuias++;
            } else if (item instanceof Vehiculo) {
                cantVehiculos++;
            } else if (item instanceof ColaboradorExterno) {
                cantColaboradores++;
            } else if (item instanceof Cliente) {
                cantClientes++;
            }
        }
        sb.append("\n").append("Total Guias: ").append(cantGuias).append(" | Total Vehiculos: ").append(cantVehiculos).append(" | Total Colaboradores: ").append(cantColaboradores).append(" | Total Clientes: ").append(cantClientes).append("\n");
        return sb.toString();
    }
}
