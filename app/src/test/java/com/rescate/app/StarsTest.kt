package com.rescate.app
// Prueba unitaria (JUnit): estrellas de calificación
import com.rescate.app.util.starsText
import org.junit.Assert.assertEquals
import org.junit.Test
// Clase de pruebas
class StarsTest {

    @Test
    fun estrellasLlenasYVacias() {  // Prueba: Estrellas llenas y vacías
        assertEquals("★★★★☆", starsText(4))
        assertEquals("★★★★★", starsText(5))
    }

    @Test
    fun puntuacionFueraDeRangoSeAjusta() {  // Prueba: Puntuación fuera de rango se ajusta
        assertEquals("☆☆☆☆☆", starsText(0))
        assertEquals("★★★★★", starsText(9))
    }
}
