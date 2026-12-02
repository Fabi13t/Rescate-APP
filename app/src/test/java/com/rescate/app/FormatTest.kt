package com.rescate.app
// Prueba unitaria (JUnit): formato de precios
import com.rescate.app.util.distanceLabel
import com.rescate.app.util.kg
import com.rescate.app.util.soles
import org.junit.Assert.assertEquals
import org.junit.Test
// Clase de pruebas
class FormatTest {

    @Test
    fun precioEnSolesConDosDecimales() {  // Prueba: Precio en soles con dos decimales
        assertEquals("S/ 6.00", 6.0.soles())
        assertEquals("S/ 12.50", 12.5.soles())
    }

    @Test
    fun kilosConUnDecimal() {  // Prueba: Kilos con un decimal
        assertEquals("18.6 kg", 18.6.kg())
    }

    @Test
    fun distanciaEnMetrosOKilometros() {  // Prueba: Distancia en metros o kilómetros
        assertEquals("350 m", 350.distanceLabel())
        assertEquals("1.6 km", 1600.distanceLabel())
    }
}
