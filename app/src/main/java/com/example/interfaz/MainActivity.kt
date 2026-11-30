package com.example.interfaz

import android.Manifest
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var esperarAlVolver = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val sharedPreferences = getSharedPreferences("AppPrefs", Context.MODE_PRIVATE)

        fun hacerLlamada() {
            val telefono = sharedPreferences.getString("PHONE_KEY", "112") ?: "112"
            val intent = Intent(Intent.ACTION_CALL, Uri.parse("tel:$telefono"))
            startActivity(intent)
        }

        findViewById<ImageButton>(R.id.btnLlamar).setOnClickListener {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {

                if (checkSelfPermission(Manifest.permission.CALL_PHONE) == PackageManager.PERMISSION_GRANTED) {
                    hacerLlamada()
                } else {
                    requestPermissions(arrayOf(Manifest.permission.CALL_PHONE), 100)
                }

            } else {
                hacerLlamada()
            }
        }

        findViewById<ImageButton>(R.id.btnWeb).setOnClickListener {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com")))
        }

        findViewById<ImageButton>(R.id.btnYoutube).setOnClickListener {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://www.youtube.com")))
        }

        findViewById<ImageButton>(R.id.btnMaps).setOnClickListener {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.es/maps/")))
        }

        findViewById<Button>(R.id.btnConfig).setOnClickListener {
            esperarAlVolver = true
            startActivity(Intent(this, ConfigActivity::class.java))
        }

        findViewById<Button>(R.id.btnChistes).setOnClickListener {
            startActivity(Intent(this, ChistesActivity::class.java))
        }
        findViewById<Button>(R.id.btnDados).setOnClickListener {
            startActivity(Intent(this, DadosActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        if (esperarAlVolver) {
            esperarAlVolver = false
            Thread.sleep(1000)
        }
    }
}