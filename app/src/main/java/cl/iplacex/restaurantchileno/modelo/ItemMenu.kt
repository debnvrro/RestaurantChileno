package cl.iplacex.restaurantchileno.modelo

/**
 * Representa un platillo disponible en la carta del restaurante.
 * @param nombre Nombre comercial del platillo.
 * @param precio Precio unitario en formato texto o numérico (en el diagrama figura como String).
 */
class ItemMenu(
    val nombre: String,
    val precio: String
) {
    /**
     * Convierte el precio a entero para cálculos seguros evitando excepciones.
     */
    fun precioEntero(): Int = precio.filter { it.isDigit() }.toIntOrNull() ?: 0
}