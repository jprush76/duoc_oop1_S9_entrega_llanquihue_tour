package cl.llanquihuetour.data;

import cl.llanquihuetour.model.Vehiculo;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class GestorVehiculos {
    public List<Vehiculo> cargarVehiculos(Path rutaArchivo) throws IOException {
        List<Vehiculo> listaVehiculos = new ArrayList<>();
        List<String> filas = Files.readAllLines(rutaArchivo, StandardCharsets.UTF_8);
        for (int i=1; i<filas.size();i++) {
            String[] datos = filas.get(i).split(";", -1);
            try {
                if(datos.length != 3) throw new IllegalArgumentException("Cantidad de columnas no corresponde.");
                listaVehiculos.add(new Vehiculo(datos[0].trim(), datos[1].trim(), Integer.parseInt(datos[2].trim()) ));
            } catch (IllegalArgumentException error) {
                System.out.println("[VEHICULOS] Fila " + (i + 1) + " ignorada: " + error.getMessage());
            }
        }
        return listaVehiculos;
    }
}
