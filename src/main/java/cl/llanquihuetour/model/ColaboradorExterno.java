package cl.llanquihuetour.model;

/**
 * Clase ColaboradorExterno
 * Hereda de Persona e implementa Interfaz Registrable
 */
public class ColaboradorExterno extends Persona implements Registrable {
    private String trabajo;

    public ColaboradorExterno() {
        super();
        this.trabajo = "No especificado";
    }

    public ColaboradorExterno(String nombre, String rut, String empresa, String trabajo) {
        super(nombre, rut, empresa);
        this.trabajo = trabajo;
    }

    public String getTrabajo() {
        return trabajo;
    }

    public void setTrabajo(String trabajo) {
        this.trabajo = trabajo;
    }

    /**
     * Override el metodo de la interfaz implementada (Registrable)
     * @return
     */
    @Override
    public String mostrarResumen() {
        return "[COLABORADOR] Nombre: " + super.getNombre() + " | Rut: " + super.getRut() + " | Empresa: " + super.getEmpresa() + " | Trabajo: " + trabajo;
    }

    @Override
    public String toString() {
        return "ColaboradorExterno{" +
                "rut='" + super.getRut() + '\'' +
                "trabajo='" + trabajo + '\'' +
                '}';
    }
}
