package cl.llanquihuetour.service;

import cl.llanquihuetour.model.Cliente;
import cl.llanquihuetour.model.Registrable;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase que representa el Servicio de la clase Cliente
 * Expone las funcionalidades de la data Cliente.
 */
public class ClienteService {
    private final List<Registrable> clientes = new ArrayList<>();

    public void agregarTodosClientes(List<Cliente> nuevos) {
        clientes.addAll(nuevos);
    }

    public List<Registrable> getListarTodosClientes() {
        return new ArrayList<>(clientes);
    }

}
