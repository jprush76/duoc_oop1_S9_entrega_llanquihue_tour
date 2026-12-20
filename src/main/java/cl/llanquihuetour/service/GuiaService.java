package cl.llanquihuetour.service;

import cl.llanquihuetour.model.Guia;
import cl.llanquihuetour.model.Registrable;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase que representa el Servicio de la clase Guia
 * Expone las funcionalidades de la data Guia.
 */
public class GuiaService {
    private final List<Registrable> guias = new ArrayList<>();

    public void agregarTodosGuias(List<Guia> nuevos) {
        guias.addAll(nuevos);
    }

    public List<Registrable> getListarTodosGuias() {
        return new ArrayList<>(guias);
    }
}
