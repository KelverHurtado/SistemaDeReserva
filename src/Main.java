import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Administrador admin = new Administrador();
        Cliente cliente = new Cliente("Juan Pérez");

        Auto auto = new Auto("A001", "Toyota", "Corolla", 2022, 50.0, "Gasolina");
        admin.anadirVehiculo(auto);

        System.out.println("Vehículos disponibles antes de la reserva:");
        List<Vehiculo> disponibles = admin.listarVehiculosDisponibles();
        for (Vehiculo v : disponibles) {
            System.out.println(v);
        }

        System.out.println("Verificando disponibilidad del auto: " + admin.verificarDisponibilidad(auto, LocalDate.now(), LocalDate.now().plusDays(5)));

        Camioneta camioneta = new Camioneta("C001", "Ford", "Ranger", 2023, 75.0, 1500.0);
        admin.anadirVehiculo(camioneta);

        try {
            LocalDate fechaInicio = LocalDate.now();
            LocalDate fechaFin = fechaInicio.plusDays(5);
            cliente.reservarVehiculo(camioneta, fechaInicio, fechaFin, false, true);

            System.out.println("Verificando disponibilidad de la camioneta después de la reserva: " + admin.verificarDisponibilidad(camioneta, LocalDate.now(), LocalDate.now().plusDays(5)));

        } catch (Exception e) {
            System.out.println("Error en la reserva: " + e.getMessage());
        }

        try {
            cliente.reservarVehiculo(camioneta, LocalDate.now().plusDays(6), LocalDate.now().plusDays(10), false, true);
        } catch (Exception e) {
            System.out.println("Error esperado: " + e.getMessage());
        }

        Moto moto = new Moto("M001", "Honda", "CBR500", 2024, 30.0, 500);
        admin.anadirVehiculo(moto);
        System.out.println("Moto: " + moto);
    }
}