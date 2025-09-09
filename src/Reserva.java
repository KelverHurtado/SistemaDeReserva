import java.time.LocalDate;

public class Reserva {
    private static int contadorId = 0;
    private String idReserva;
    private Cliente cliente;
    private Vehiculo vehiculo;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private double costoTotal;

    public Reserva(Cliente cliente, Vehiculo vehiculo, LocalDate fechaInicio, LocalDate fechaFin) {
        this.idReserva = "RES-" + (++contadorId);
        this.cliente = cliente;
        this.vehiculo = vehiculo;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
    }

    public void confirmarReserva(boolean seguro, boolean gps) {
        long dias = fechaInicio.until(fechaFin).getDays();
        this.costoTotal = vehiculo.calcularPrecio((int) dias, seguro, gps);
        vehiculo.setDisponibilidad(false);
        System.out.println("Reserva " + idReserva + " confirmada para el vehículo " + vehiculo.getModelo() + " con un costo total de $" + costoTotal);
    }

    public String getIdReserva() { return idReserva; }
    public Cliente getCliente() { return cliente; }
    public Vehiculo getVehiculo() { return vehiculo; }
    public LocalDate getFechaInicio() { return fechaInicio; }
    public LocalDate getFechaFin() { return fechaFin; }
    public double getCostoTotal() { return costoTotal; }
}