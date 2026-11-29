package com.example.interfaz

import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import android.widget.ProgressBar
import android.widget.RadioButton
import android.widget.CheckBox
import android.widget.DatePicker

class ConfigActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_config)

        val etPhoneConfig = findViewById<EditText>(R.id.etPhoneConfig)
        val btnSave = findViewById<Button>(R.id.btnSave)
        val btnReturn = findViewById<Button>(R.id.btnReturn)
        val rbPersonal = findViewById<RadioButton>(R.id.rbPersonal)
        val cbConfirmarConfig = findViewById<CheckBox>(R.id.cbConfirmarConfig)
        val dpFechaConfig = findViewById<DatePicker>(R.id.dpFechaConfig)
        val pbConfig = findViewById<ProgressBar>(R.id.pbConfig)

        val sharedPreferences = getSharedPreferences("AppPrefs", Context.MODE_PRIVATE)
        etPhoneConfig.setText(sharedPreferences.getString("PHONE_KEY", "112"))
        cbConfirmarConfig.isChecked = sharedPreferences.getBoolean("CONFIRMADO_KEY", false)

        fun actualizarBarra(confirmado: Boolean) {
            val phoneTieneTexto = etPhoneConfig.text.toString().trim().isNotEmpty()
            var progreso = 0
            if (phoneTieneTexto) progreso += 40
            if (confirmado) progreso += 60
            pbConfig.progress = progreso
        }
        actualizarBarra(cbConfirmarConfig.isChecked)

        cbConfirmarConfig.setOnCheckedChangeListener { _, isChecked ->
            actualizarBarra(isChecked)
        }
        btnSave.setOnClickListener {
            val telefono = etPhoneConfig.text.toString().trim()
            val tipo = if (rbPersonal.isChecked) "Personal" else "Trabajo"
            val confirmado = cbConfirmarConfig.isChecked
            val fecha = "${dpFechaConfig.dayOfMonth}/${dpFechaConfig.month + 1}/${dpFechaConfig.year}"
            actualizarBarra(confirmado)

            with(sharedPreferences.edit()) {
                putString("PHONE_KEY", telefono.ifEmpty { "112" })
                putString("TIPO_USO_KEY", tipo)
                putBoolean("CONFIRMADO_KEY", confirmado)
                putString("FECHA_KEY", fecha)
                putInt("PROGRESO_KEY", pbConfig.progress)
                apply()
            }
            Toast.makeText(this, "Guardado con éxito", Toast.LENGTH_SHORT).show()
        }
        btnReturn.setOnClickListener {
            finish()
        }
    }
}