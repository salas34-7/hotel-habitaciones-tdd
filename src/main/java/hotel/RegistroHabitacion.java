package hotel;

import java.time.LocalDate;

public class RegistroHabitacion {

    public String registrar(String habitacion, String cliente, LocalDate fechaReserva) {
        if (habitacion == null || habitacion.isBlank()
                || cliente == null || cliente.isBlank()
                || fechaReserva == null) {
            return "Debe ingresar los datos requeridos";
        }
        return null;
    }
}