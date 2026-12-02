package com.rescate.app.util
// Formato de precios (S/ 0.00)
import java.util.Locale
// 12.5 -> "S/ 12.50"
fun Double.soles(): String = "S/ " + String.format(Locale.US, "%.2f", this)
// 1.25 -> "1.3 kg"
fun Double.kg(): String = String.format(Locale.US, "%.1f kg", this)
// 850 -> "850 m", 1500 -> "1.5 km"
fun Int.distanceLabel(): String = if (this < 1000) "$this m" else String.format(Locale.US, "%.1f km", this / 1000f)
// 3 -> "★★★☆☆"
fun starsText(n: Int): String {
    val full = n.coerceIn(0, 5)
    return "★".repeat(full) + "☆".repeat(5 - full)
}
