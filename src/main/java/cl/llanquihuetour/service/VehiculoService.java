package cl.llanquihuetour.service;

import cl.llanquihuetour.model.Registrable;
import cl.llanquihuetour.model.Vehiculo;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase que representa el Servicio de la clase Vehiculo
 * Expone las funcionalidades de la data Vehiculo.
 */
public class VehiculoService {
    private final List<Registrable> vehiculos = new ArrayList<>();

    public void agregarTodosVehiculos(List<Vehiculo> nuevos) {
        vehiculos.addAll(nuevos);
    }

    public List<Registrable> getListarTodosVehiculos() {
        return new ArrayList<>(vehiculos);
    }

}
