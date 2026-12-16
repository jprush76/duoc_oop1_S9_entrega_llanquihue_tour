package cl.llanquihuetour.model;

public class ColaboradorExterno extends Persona implements Registrable {
    private String trabajo;

    public ColaboradorExterno() {
        super();
        this.trabajo = "No especificado";
    }

    public ColaboradorExterno(String nombre, String empresa, String trabajo) {
        super(nombre, empresa);
        this.trabajo = trabajo;
    }

    public String getTrabajo() {
        return trabajo;
    }

    public void setTrabajo(String trabajo) {
        this.trabajo = trabajo;
    }

    @Override
    public String mostrarResumen() {
        return "[COLABORADOR] Nombre: " + super.getNombre() + " | Trabajo: " + trabajo;
    }

    @Override
    public String toString() {
        return "ColaboradorExterno{" +
                "trabajo='" + trabajo + '\'' +
                '}';
    }
}
