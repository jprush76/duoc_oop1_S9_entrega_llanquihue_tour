package cl.llanquihuetour.model;

import cl.llanquihuetour.exceptions.RutInvalidoException;


/**
 * Clase abstracta Persona.
 * De esta clase heredan Guia, ColaboradorExterno, Cliente
 */
public abstract class Persona {
    private String nombre;
    private Rut rut;
    private String empresa;

    public Persona() {
        this.nombre = "Sin nombre";
        this.empresa = "No aplica";
        try {
            this.rut = new Rut("1-9");
        }  catch (RutInvalidoException e) {
            System.out.println("Rut Error: " + e.getMessage());
        }
    }

    public Persona(String nombre, String rut, String empresa) {
        this.nombre = nombre;
        this.empresa = empresa;
        try {
            this.rut = new Rut(rut);
        }  catch (RutInvalidoException e) {
            System.out.println("Rut Error: " + e.getMessage());
        }
    }

    public String getNombre() {
        return nombre;
    }

    public String getEmpresa() {
        return empresa;
    }

    public Rut getRut() { return rut; }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }

    public void setRut(String rut) {
        try {
            this.rut = new Rut(rut);
        }  catch (RutInvalidoException e) {
            System.out.println("Rut Error: " + e.getMessage());
        }
    }

    @Override
    public String toString() {
        return "Persona{" +
                "nombre='" + nombre + '\'' +
                ", rut='" + rut + '\'' +
                ", empresa='" + empresa + '\'' +
                '}';
    }
}
