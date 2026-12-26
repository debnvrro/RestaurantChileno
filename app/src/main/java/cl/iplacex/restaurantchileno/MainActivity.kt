package cl.iplacex.restaurantchileno

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SwitchCompat
import cl.iplacex.restaurantchileno.modelo.CuentaMesa
import cl.iplacex.restaurantchileno.modelo.ItemMenu
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var etCantPastel: EditText
    private lateinit var etCantCazuela: EditText
    private lateinit var tvSubtotalPastel: TextView
    private lateinit var tvSubtotalCazuela: TextView
    private lateinit var tvMontoComida: TextView
    private lateinit var tvMontoPropina: TextView
    private lateinit var tvMontoTotal: TextView
    private lateinit var swPropina: SwitchCompat

    private val pastelChoclo = ItemMenu("Pastel de Choclo", "12000")
    private val cazuela = ItemMenu("Cazuela", "10000")
    private val cuentaMesa = CuentaMesa(mesa = 1)

    // Formateador de moneda chilena (CLP) sin decimales
    private val formatoCLP: NumberFormat = NumberFormat.getCurrencyInstance(Locale.Builder().setLanguage("es").setRegion("CL").build()).apply {
        maximumFractionDigits = 0
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recuperarControles()
        inicializarCuenta()
        configurarEventos()
        actualizarPantalla()
    }

    private fun recuperarControles() {
        etCantPastel = findViewById(R.id.etCantPastel)
        etCantCazuela = findViewById(R.id.etCantCazuela)
        tvSubtotalPastel = findViewById(R.id.tvSubtotalPastel)
        tvSubtotalCazuela = findViewById(R.id.tvSubtotalCazuela)
        tvMontoComida = findViewById(R.id.tvMontoComida)
        tvMontoPropina = findViewById(R.id.tvMontoPropina)
        tvMontoTotal = findViewById(R.id.tvMontoTotal)
        swPropina = findViewById(R.id.swPropina)
    }

    private fun inicializarCuenta() {
        cuentaMesa.agregarItem(pastelChoclo, 0)
        cuentaMesa.agregarItem(cazuela, 0)
        cuentaMesa.aceptaPropina = swPropina.isChecked
    }

    private fun configurarEventos() {
        val textWatcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) = Unit

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                actualizarCantidadesYCalcular()
            }

            override fun afterTextChanged(s: Editable?) = Unit
        }

        etCantPastel.addTextChangedListener(textWatcher)
        etCantCazuela.addTextChangedListener(textWatcher)

        swPropina.setOnCheckedChangeListener { _, isChecked ->
            cuentaMesa.aceptaPropina = isChecked
            actualizarPantalla()
        }
    }

    private fun actualizarCantidadesYCalcular() {
        val cantPastel = etCantPastel.text.toString().toIntOrNull() ?: 0
        val cantCazuela = etCantCazuela.text.toString().toIntOrNull() ?: 0

        cuentaMesa.agregarItem(pastelChoclo, cantPastel)
        cuentaMesa.agregarItem(cazuela, cantCazuela)
        actualizarPantalla()
    }

    private fun actualizarPantalla() {
        val subtotalPastel = pastelChoclo.precioEntero() * (etCantPastel.text.toString().toIntOrNull() ?: 0)
        val subtotalCazuela = cazuela.precioEntero() * (etCantCazuela.text.toString().toIntOrNull() ?: 0)

        tvSubtotalPastel.text = formatoCLP.format(subtotalPastel)
        tvSubtotalCazuela.text = formatoCLP.format(subtotalCazuela)
        tvMontoComida.text = formatoCLP.format(cuentaMesa.calcularTotalSinPropina())
        tvMontoPropina.text = formatoCLP.format(cuentaMesa.calcularPropina())
        tvMontoTotal.text = formatoCLP.format(cuentaMesa.calcularTotalConPropina())
    }
}