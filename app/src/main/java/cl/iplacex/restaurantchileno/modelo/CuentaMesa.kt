package cl.iplacex.restaurantchileno.modelo

/**
 * Administra los ítems agregados a una mesa y los cálculos de cuenta y propina.
 */
class CuentaMesa(
    val mesa: Int
) {
    // Lista mutable privada para encapsular el estado interno de la cuenta
    private val _items: MutableList<ItemMesa> = mutableListOf()

    // Indica si se aplica la propina legal/sugerida del 10%
    var aceptaPropina: Boolean = true

    fun agregarItem(itemMenu: ItemMenu, cantidad: Int) {
        val existente = _items.find { it.itemMenu.nombre == itemMenu.nombre }
        if (existente != null) {
            existente.cantidad = cantidad
        } else {
            _items.add(ItemMesa(itemMenu, cantidad))
        }
    }

    fun agregarItem(itemMesa: ItemMesa) {
        agregarItem(itemMesa.itemMenu, itemMesa.cantidad)
    }

    fun obtenerItems(): List<ItemMesa> = _items.toList()

    /**
     * Suma los subtotales de todos los ítems sin incluir propina.
     */
    fun calcularTotalSinPropina(): Int {
        var total = 0
        for (item in _items) {
            total += item.calcularSubtotal()
        }
        return total
    }

    /**
     * Calcula el 10% de propina si aceptaPropina es true; en caso contrario retorna 0.
     */
    fun calcularPropina(): Int {
        if (!aceptaPropina) return 0
        return (calcularTotalSinPropina() * 0.10).toInt()
    }

    /**
     * Calcula el total final sumando comida + propina.
     */
    fun calcularTotalConPropina(): Int {
        return calcularTotalSinPropina() + calcularPropina()
    }
}