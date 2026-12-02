package com.rescate.app
// Prueba unitaria (JUnit): validaciones del formulario
import com.rescate.app.ui.auth.Validators
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
// Clase de pruebas
class ValidatorsTest {

    @Test
    fun correoValidoNoDaError() {  // Prueba: Correo válido no da error
        assertNull(Validators.email("vecino@rescate.pe"))
    }

    @Test
    fun correoVacioPideIngresarlo() {  // Prueba: Correo vacío pide ingresarlo
        assertEquals("Ingresa tu correo electrónico.", Validators.email(""))
    }

    @Test
    fun correoSinArrobaEsInvalido() {  // Prueba: Correo sin arroba es inválido
        assertEquals("El correo no es válido.", Validators.email("vecino.rescate.pe"))
    }

    @Test
    fun celularDebeTener9DigitosYEmpezarCon9() {  // Prueba: Celular debe tener 9 dígitos y empezar con 9
        assertNull(Validators.phone("912345678"))
        assertNotNull(Validators.phone("12345678"))
        assertNotNull(Validators.phone("812345678"))
    }

    @Test
    fun contrasenaCortaOSinNumerosEsRechazada() {  // Prueba: Contraseña corta o sin números es rechazada
        assertNotNull(Validators.password("abc12"))
        assertNotNull(Validators.password("solamenteletras"))
        assertNull(Validators.password("rescate2026"))
    }

    @Test
    fun seguridadDeContrasenaAumentaConComplejidad() {  // Prueba: Seguridad de contraseña aumenta con complejidad
        val debil = Validators.strength("abc")
        val fuerte = Validators.strength("Rescate#2026segura")
        assertTrue(fuerte > debil)
        assertTrue(fuerte <= 100)
    }
}
