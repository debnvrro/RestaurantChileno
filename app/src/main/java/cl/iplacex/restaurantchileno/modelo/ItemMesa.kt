package cl.iplacex.restaurantchileno.modelo

/**
 * Representa un ítem consumido en una mesa, asociando un platillo con su cantidad.
 */
class ItemMesa(
    val itemMenu: ItemMenu,
    var cantidad: Int
) {
    /**
     * Calcula el subtotal multiplicando la cantidad por el precio unitario del platillo.
     */
    fun calcularSubtotal(): Int {
        val cantidadSegura = if (cantidad < 0) 0 else cantidad
        return itemMenu.precioEntero() * cantidadSegura
    }
}