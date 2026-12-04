package hotel;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RegistroHabitacionTest {

    private final RegistroHabitacion registro = new RegistroHabitacion();

    @Test
    @DisplayName("Mostrar error cuando hay un campo en blanco")
    void shouldShowRequiredDataMessageWhenFieldIsBlank() {
        String mensaje = registro.registrar("", "Carlos", LocalDate.now().plusDays(1));

        assertEquals("Debe ingresar los datos requeridos", mensaje);
    }

    @Test
    @DisplayName("Mostrar error cuando la habitación no es válida")
    void shouldShowInvalidRoomMessageWhenRoomIsInvalid() {
        String mensaje = registro.registrar("400", "Carlos", LocalDate.now().plusDays(1));

        assertEquals("Ingrese una habitación valida", mensaje);
    }

    @Test
    @DisplayName("Mostrar error cuando el nombre del cliente es muy corto")
    void shouldShowShortNameMessageWhenClientNameHasLessThanFourLetters() {
        String mensaje = registro.registrar("101", "Ana", LocalDate.now().plusDays(1));

        assertEquals("Recuerde que el nombre del cliente debe contener al menos cuatro caracteres", mensaje);
    }

    @Test
    @DisplayName("Mostrar error cuando la fecha de reserva no es mayor a la actual")
    void shouldShowInvalidDateMessageWhenReservationDateIsNotInTheFuture() {
        String mensaje = registro.registrar("101", "Carlos", LocalDate.now());

        assertEquals("Debe ingresar una fecha valida", mensaje);
    }

    @Test
    @DisplayName("Mostrar mensaje de éxito cuando todos los datos son válidos")
    void shouldShowSuccessMessageWhenAllDataIsValid() {
        String mensaje = registro.registrar("101", "Carlos", LocalDate.now().plusDays(1));

        assertEquals("El registro ha sido exitoso", mensaje);
    }
}