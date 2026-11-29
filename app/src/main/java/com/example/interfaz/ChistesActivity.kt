package com.example.interfaz

import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class ChistesActivity : AppCompatActivity(), TextToSpeech.OnInitListener {

    private lateinit var tts: TextToSpeech
    private var vozLista = false

    private val chistes = listOf(
        "No es que seas feo, es que tu cara hace que el espejo pida baja médica.",
        "¿Cuál es la diferencia entre tú y una batería? Que la batería sí tiene algo positivo.",
        "Me dijo un amigo que no tiene filtros. Le dije que tampoco tiene vergüenza, pero eso ya se nota.",
        "Hay gente que aporta luz al entrar en una habitación, y luego estás tú, que apagas las ganas de vivir.",
        "El médico me dijo que me queda poco tiempo. Le dije que no se preocupe, que con lo lento que vas tú igual me adelanto.",
        "No eres tonto, es que tienes una relación a distancia con la lógica.",
        "Mi abuelo siempre decía que de los errores se aprende. Por eso te mira y calla.",
        "¿Qué tienen en común un paracaídas que no abre y tu plan de vida? Que ambos acaban mal.",
        "Tu autoestima es tan alta que se cree que el Wi-Fi del vecino va por ti.",
        "A veces hablas como si cobraras por decir tonterías, y ni así te harían rico."
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_chistes)

        val tvChiste = findViewById<TextView>(R.id.tvChiste)
        val btnChiste = findViewById<Button>(R.id.btnChiste)
        val btnVolverChistes = findViewById<Button>(R.id.btnVolverChistes)

        tts = TextToSpeech(this, this)

        btnChiste.setOnClickListener {
            val chisteAleatorio = chistes.random()
            tvChiste.text = chisteAleatorio
            if (vozLista) {
                tts.speak(chisteAleatorio, TextToSpeech.QUEUE_FLUSH, null, null)
            }
        }

        btnVolverChistes.setOnClickListener {
            finish()
        }
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            val res = tts.setLanguage(Locale.forLanguageTag("es-ES"))
            vozLista = res != TextToSpeech.LANG_MISSING_DATA && res != TextToSpeech.LANG_NOT_SUPPORTED
        }
    }

    override fun onDestroy() {
        tts.stop()
        tts.shutdown()
        super.onDestroy()
    }
}