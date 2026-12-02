package com.rescate.app.ui.auth
// Validaciones del formulario: correo, celular y contraseña
object Validators {
    private val EMAIL = Regex("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
    // Correo vacío o sin formato -> mensaje de error
    fun email(value: String): String? = when {
        value.isBlank() -> "Ingresa tu correo electrónico."
        !EMAIL.matches(value) -> "El correo no es válido."
        else -> null
    }
    // Campo obligatorio
    fun required(value: String, field: String): String? =
        if (value.isBlank()) "Ingresa tus $field." else null
    // Celular: 9 dígitos y empieza con 9
    fun phone(value: String): String? =
        if (value.length != 9 || !value.startsWith("9")) "Ingresa un celular de 9 dígitos." else null
    // Contraseña: mínimo 8 caracteres con letras y números
    fun password(value: String): String? = when {
        value.length < 8 -> "Usa al menos 8 caracteres."
        !value.any { it.isDigit() } || !value.any { it.isLetter() } -> "Incluye letras y números."
        else -> null
    }

    // Nivel de seguridad de la contraseña (0 a 100)
    fun strength(value: String): Int {
        var score = 0
        if (value.length >= 8) score += 30
        if (value.length >= 12) score += 15
        if (value.any { it.isDigit() }) score += 20
        if (value.any { it.isUpperCase() }) score += 15
        if (value.any { !it.isLetterOrDigit() }) score += 20
        return score.coerceAtMost(100)
    }
}
