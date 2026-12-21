package lectmocity.modelo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LibroTest {
    @Test
    void newBookStartsAvailable() {
        Libro libro = new Libro(1, "Clean Code", "Robert C. Martin");
        assertEquals("Disponible", libro.getEstado().obtenerEstado());
    }

    @Test
    void availableBookCanBeBorrowedOnlyOnce() {
        Libro libro = new Libro(1, "Clean Code", "Robert C. Martin");
        assertTrue(libro.prestar());
        assertEquals("Prestado", libro.getEstado().obtenerEstado());
        assertFalse(libro.prestar());
    }

    @Test
    void borrowedBookCanBeReturned() {
        Libro libro = new Libro(1, "Clean Code", "Robert C. Martin");
        assertTrue(libro.prestar());
        assertTrue(libro.devolver());
        assertEquals("Disponible", libro.getEstado().obtenerEstado());
        assertFalse(libro.devolver());
    }

    @Test
    void reservationCanTransitionToBorrowed() {
        Libro libro = new Libro(1, "Clean Code", "Robert C. Martin");
        assertTrue(libro.reservar());
        assertEquals("Reservado", libro.getEstado().obtenerEstado());
        assertFalse(libro.reservar());
        assertTrue(libro.prestar());
        assertEquals("Prestado", libro.getEstado().obtenerEstado());
    }

    @Test
    void constructorRejectsInvalidIdAndBlankFields() {
        assertAll(
            () -> assertThrows(IllegalArgumentException.class, () -> new Libro(0, "Título", "Autor")),
            () -> assertThrows(IllegalArgumentException.class, () -> new Libro(1, " ", "Autor")),
            () -> assertThrows(IllegalArgumentException.class, () -> new Libro(1, "Título", null))
        );
    }
}
