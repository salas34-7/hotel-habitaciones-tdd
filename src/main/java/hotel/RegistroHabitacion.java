package hotel;

import java.time.LocalDate;

public class RegistroHabitacion {

    static final String DATOS_REQUERIDOS = "Debe ingresar los datos requeridos";
    static final String HABITACION_INVALIDA = "Ingrese una habitación valida";
    static final String NOMBRE_CORTO =
            "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";
    static final String FECHA_INVALIDA = "Debe ingresar una fecha valida";
    static final String REGISTRO_EXITOSO = "El registro ha sido exitoso";

    public String registrar(String habitacion, String cliente, LocalDate fechaReserva) {
        if (estaEnBlanco(habitacion) || estaEnBlanco(cliente) || fechaReserva == null) {
            return DATOS_REQUERIDOS;
        }
        if (!habitacion.matches("[123][0-9]{2}")) {
            return HABITACION_INVALIDA;
        }
        if (contarLetras(cliente) < 4) {
            return NOMBRE_CORTO;
        }
        if (!fechaReserva.isAfter(LocalDate.now())) {
            return FECHA_INVALIDA;
        }
        return REGISTRO_EXITOSO;
    }

    private boolean estaEnBlanco(String valor) {
        return valor == null || valor.isBlank();
    }

    private int contarLetras(String texto) {
        return texto.replaceAll("[^\\p{L}]", "").length();
    }
}