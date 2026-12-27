package com.example.restaurantapp

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.Switch
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.restaurantapp.modelo.CuentaMesa
import com.example.restaurantapp.modelo.ItemMenu
import com.example.restaurantapp.modelo.ItemMesa
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {
    // Vistas de la pantalla
    private lateinit var etCantPastel: EditText
    private lateinit var etCantCazuela: EditText
    private lateinit var tvSubtotalPastel: TextView
    private lateinit var tvSubtotalCazuela: TextView
    private lateinit var tvTotalComida: TextView
    private lateinit var tvMontoPropina: TextView
    private lateinit var tvTotalFinal: TextView
    private lateinit var swPropina: Switch

    // Objetos del modelo
    private lateinit var cuentaMesa: CuentaMesa
    private lateinit var itemPastel: ItemMesa
    private lateinit var itemCazuela: ItemMesa

    // Formato de pesos chilenos
    private val formatoMoneda: NumberFormat =
        NumberFormat.getCurrencyInstance(Locale("es", "CL"))

    // Prepara la pantalla, los objetos y los eventos
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val pastelMenu = ItemMenu("Pastel de Choclo", 12000)
        val cazuelaMenu = ItemMenu("Cazuela", 10000)
        itemPastel = ItemMesa(pastelMenu, 0)
        itemCazuela = ItemMesa(cazuelaMenu, 0)
        cuentaMesa = CuentaMesa(1)
        cuentaMesa.agregarItem(itemPastel)
        cuentaMesa.agregarItem(itemCazuela)

        etCantPastel = findViewById(R.id.etCantPastel)
        etCantCazuela = findViewById(R.id.etCantCazuela)
        tvSubtotalPastel = findViewById(R.id.tvSubtotalPastel)
        tvSubtotalCazuela = findViewById(R.id.tvSubtotalCazuela)
        tvTotalComida = findViewById(R.id.tvTotalComida)
        tvMontoPropina = findViewById(R.id.tvMontoPropina)
        tvTotalFinal = findViewById(R.id.tvTotalFinal)
        swPropina = findViewById(R.id.swPropina)

        configurarEventos()
        actualizarPantalla()
    }

    // Escucha los cambios de cantidades y propina
    private fun configurarEventos() {
        observarCantidad(etCantPastel, itemPastel)
        observarCantidad(etCantCazuela, itemCazuela)

        swPropina.setOnCheckedChangeListener { _, isChecked ->
            cuentaMesa.aceptaPropina = isChecked
            actualizarPantalla()
        }
    }

    // Actualiza la cantidad de un plato cuando cambia el texto
    private fun observarCantidad(campo: EditText, item: ItemMesa) {
        campo.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                item.cantidad = s.toString().toIntOrNull() ?: 0
                actualizarPantalla()
            }
        })
    }

    // Muestra los subtotales y totales en pesos chilenos
    private fun actualizarPantalla() {
        tvSubtotalPastel.text = formatoMoneda.format(itemPastel.calcularSubtotal())
        tvSubtotalCazuela.text = formatoMoneda.format(itemCazuela.calcularSubtotal())
        tvTotalComida.text = formatoMoneda.format(cuentaMesa.calcularTotalSinPropina())
        tvMontoPropina.text = formatoMoneda.format(cuentaMesa.calcularPropina())
        tvTotalFinal.text = formatoMoneda.format(cuentaMesa.calcularTotalConPropina())
    }
}
