import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private static int contadorId = 0;
    private String idCliente;
    private String nombre;
    private List<Reserva> reservas;

    public Cliente(String nombre) {
        this.idCliente = "CLI-" + (++contadorId);
        this.nombre = nombre;
        this.reservas = new ArrayList<>();
    }

    public void reservarVehiculo(Vehiculo vehiculo, LocalDate fechaInicio, LocalDate fechaFin, boolean seguro, boolean gps) throws Exception {
        if (!vehiculo.isDisponibilidad()) {
            throw new Exception("El vehículo no está disponible para el periodo solicitado.");
        }
        if (fechaInicio.isAfter(fechaFin) || fechaInicio.isBefore(LocalDate.now())) {
            throw new Exception("Fechas de reserva incorrectas.");
        }
        
        Reserva nuevaReserva = new Reserva(this, vehiculo, fechaInicio, fechaFin);
        nuevaReserva.confirmarReserva(seguro, gps);
        reservas.add(nuevaReserva);
        System.out.println("Reserva realizada con éxito para " + nombre);
    }

    public String getIdCliente() { return idCliente; }
    public String getNombre() { return nombre; }
    public List<Reserva> getReservas() { return reservas; }
}