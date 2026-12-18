package cl.llanquihuetour.model;

/**
 * Clase Cliente.
 * Hereda de Persona e implementa Interfaz Registrable
 */
public class Cliente extends Persona implements Registrable {
    private String contactoEmergencia;
    private String necesidadesEspeciales;

    public Cliente() {
        super();
        contactoEmergencia = "";
        necesidadesEspeciales = "";
    }

    public Cliente(String nombre, String rut, String empresa, String contactoEmergencia, String necesidadesEspeciales) {
        super(nombre, rut, empresa);
        this.contactoEmergencia = contactoEmergencia;
        this.necesidadesEspeciales = necesidadesEspeciales;
    }

    public String getContactoEmergencia() {
        return contactoEmergencia;
    }

    public void setContactoEmergencia(String contactoEmergencia) {
        this.contactoEmergencia = contactoEmergencia;
    }

    public String getNecesidadesEspeciales() {
        return necesidadesEspeciales;
    }

    public void setNecesidadesEspeciales(String necesidadesEspeciales) {
        this.necesidadesEspeciales = necesidadesEspeciales;
    }

    /**
     * Override el metodo de la interfaz implementada (Registrable)
     * @return
     */
    @Override
    public String mostrarResumen() {
        return "[CLIENTE] Nombre: " + super.getNombre() + " | Rut: " + super.getRut() + " | Empresa: " + super.getEmpresa() + " | C. Emergencia: " + contactoEmergencia + " | N. Especial: " + necesidadesEspeciales;
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "rut='" + super.getRut() + '\'' +
                "contactoEmergencia='" + contactoEmergencia + '\'' +
                ", necesidadesEspeciales='" + necesidadesEspeciales + '\'' +
                '}';
    }
}
