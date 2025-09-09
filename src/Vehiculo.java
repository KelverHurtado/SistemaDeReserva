public abstract class Vehiculo {
    private String idVehiculo;
    private String marca;
    private String modelo;
    private int año;
    private double costoDiario;
    private boolean disponibilidad;

    public Vehiculo(String idVehiculo, String marca, String modelo, int año, double costoDiario) {
        this.idVehiculo = idVehiculo;
        this.marca = marca;
        this.modelo = modelo;
        this.año = año;
        this.costoDiario = costoDiario;
        this.disponibilidad = true;
    }

    public double calcularPrecio(int dias, boolean seguro, boolean gps) {
        double costoBase = costoDiario * dias;
        if (seguro) {
            costoBase += costoDiario * 0.10 * dias;
        }
        if (gps) {
            costoBase += 5.0 * dias;
        }
        return costoBase;
    }

    public String getIdVehiculo() {
        return idVehiculo;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getAño() {
        return año;
    }

    public double getCostoDiario() {
        return costoDiario;
    }

    public boolean isDisponibilidad() {
        return disponibilidad;
    }

    public void setDisponibilidad(boolean disponibilidad) {
        this.disponibilidad = disponibilidad;
    }

    @Override
    public String toString() {
        return "ID: " + idVehiculo + ", Marca: " + marca + ", Modelo: " + modelo + ", Año: " + año + ", Costo Diario: $"
                + costoDiario + ", Disponible: " + disponibilidad;
    }
}