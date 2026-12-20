package cl.llanquihuetour.service;

import cl.llanquihuetour.model.ColaboradorExterno;
import cl.llanquihuetour.model.Registrable;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase que representa el Servicio de la clase ColaboradorExterno
 * Expone las funcionalidades de la data ColaboradorExterno.
 */
public class ColaboradorService {
    private final List<Registrable> colaboradores = new ArrayList<>();

    public void agregarTodosColaboradores(List<ColaboradorExterno> nuevos) {
        colaboradores.addAll(nuevos);
    }

    public List<Registrable> getListarTodosColaboradores() {
        return new ArrayList<>(colaboradores);
    }

}
