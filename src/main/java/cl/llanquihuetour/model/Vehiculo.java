package cl.llanquihuetour.model;

public class Vehiculo implements Registrable {
    private String marca;
    private String modelo;
    private int capacidad;

    public Vehiculo() {
        this.marca = "Sin Marca";
        this.modelo = "Sin Modelo";
        this.capacidad = 0;
    }

    public Vehiculo(String marca, String modelo, int capacidad) {
        this.marca = marca;
        this.modelo = modelo;
        this.setCapacidad(capacidad);
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        if (capacidad <= 0 ) {
            throw new IllegalArgumentException("Capacidad del veículo debe ser > 0");
        }
        this.capacidad = capacidad;
    }

    @Override
    public String mostrarResumen() {
        return "[VEHÍCULO] Marca: " + marca + " | Modelo: " + modelo + " | Capacidad: " + capacidad + " pasajeros";
    }

    @Override
    public String toString() {
        return "Vehiculo{" +
                "marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", capacidad=" + capacidad +
                '}';
    }
}
