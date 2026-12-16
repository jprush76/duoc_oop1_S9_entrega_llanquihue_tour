package cl.llanquihuetour.model;

public class Guia extends Persona implements Registrable {
    private String especialidad;

    public Guia() {
        super();
        this.especialidad = "Sin Especialidad";
    }

    public Guia(String nombre, String empresa, String especialidad) {
        super(nombre, empresa);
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

    @Override
    public String mostrarResumen() {
        return "[GUÍA] Nombre: " + super.getNombre() + " | Especialidad: " + especialidad;
    }

    @Override
    public String toString() {
        return "Guia{" +
                "especialidad='" + especialidad + '\'' +
                '}';
    }
}
