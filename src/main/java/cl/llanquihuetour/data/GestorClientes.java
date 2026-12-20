package cl.llanquihuetour.data;

import cl.llanquihuetour.model.Cliente;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class GestorClientes {
    public List<Cliente> cargarClientes(Path rutaArchivo)  throws IOException {
        List<Cliente> listaClientes = new ArrayList<>();
        List<String> filas = Files.readAllLines(rutaArchivo, StandardCharsets.UTF_8);
        for (int i=1; i<filas.size();i++) {
            String[] datos = filas.get(i).split(";", -1);
            try {
                if(datos.length != 5) throw new IllegalArgumentException("Cantidad de columnas no corresponde.");
                listaClientes.add(new Cliente(datos[0].trim(), datos[1].trim(), datos[2].trim(), datos[3].trim(), datos[4].trim()));
            } catch (IllegalArgumentException error) {
                System.out.println("[CLIENTES] Fila " + (i + 1) + " ignorada: " + error.getMessage());
            }
        }
        return listaClientes;
    }
}
