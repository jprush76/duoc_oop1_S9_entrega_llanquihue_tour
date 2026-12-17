package cl.llanquihuetour.model;

/**
 * Clase Guia.
 * Hereda de Persona e implementa Interfaz Registrable
 */
public class Guia extends Persona implements Registrable {
    private String especialidad;

    public Guia() {
        super();
        this.especialidad = "Sin Especialidad";
    }

    public Guia(String nombre, String rut, String empresa, String especialidad) {
        super(nombre, rut, empresa);
        this.especialidad = especialidad;
    }

    public String getNombre() {
        return super.getNombre();
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    /**
     * Override el metodo de la interfaz implementada (Registrable)
     * @return
     */
    @Override
    public String mostrarResumen() {
        return "[GUÍA] Nombre: " + super.getNombre() + " | Rut: " + super.getRut() + " | Empresa: " + super.getEmpresa() + " | Especialidad: " + especialidad;
    }

    @Override
    public String toString() {
        return "Guia{" +
                "rut='" + super.getRut() + '\'' +
                "especialidad='" + especialidad + '\'' +
                '}';
    }
}
