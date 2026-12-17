package cl.llanquihuetour.model;

import cl.llanquihuetour.exceptions.RutInvalidoException;

/**
 * Clase Rut
 * Encapsulamiento de la funcionalidad y validación de Rut.
 */
public class Rut {
    private final int numero;
    private final String dv;

    /**
     * Constructor
     * @param rutBase
     * @throws RutInvalidoException
     */
    public Rut(String rutBase) throws RutInvalidoException {
        if (rutBase.isEmpty() || rutBase == null) {
            throw new RutInvalidoException("El RUT no puede estar vacío.");
        }

        // Limpia los puntos si se ingresaron, conserva el '-' para comparar con el regex
        String rutLimpio = rutBase.trim().replace(".", "").toUpperCase();
        if (!rutLimpio.matches("[0-9]+-[0-9K]")) {
            throw new RutInvalidoException("Formato de RUT inválido.");
        }

        // Separar el rut en cuerpo y dv, para despues poder verificar mediante cálculo matemático si es correcto.
        String[] partes = rutLimpio.split("-");
        int num = Integer.parseInt(partes[0]);
        String digitoV = partes[1];

        if (!verificarRut(num, digitoV)) {
            throw new RutInvalidoException("El rut ingresado no es válido.");
        }

        // Asigna el valor del rut si pasa todas las verificaciones
        this.numero = num;
        this.dv = digitoV;

    }

    /**
     * Metodo que verifica la veracidad del rut.
     * @param cuerpo
     * @param dv
     * @return
     */
    private boolean verificarRut(int cuerpo, String dv) {
        if (cuerpo <= 0 || dv == null || dv.isBlank()) {
            return false;
        }

        int suma = 0;
        int multiplicador = 2;
        int aux = cuerpo;

        while (aux > 0) {
            suma += (aux % 10) * multiplicador;
            aux /= 10;
            multiplicador = (multiplicador == 7) ? 2 : multiplicador + 1;
        }

        int resto = 11 - (suma % 11);
        String dvCalculado;

        if (resto == 11) {
            dvCalculado = "0";
        } else if (resto == 10) {
            dvCalculado = "K";
        } else {
            dvCalculado = String.valueOf(resto);
        }

        return dvCalculado.equalsIgnoreCase(dv.trim());
    }

    @Override
    public String toString() {
        return numero + "-" + dv;
    }
}
