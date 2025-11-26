package com.example.ejerciciomenuopciones

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.ejerciciomenuopciones.databinding.ActivityScrollingAsirBinding

class ScrollingASIR : AppCompatActivity() {

    private lateinit var binding: ActivityScrollingAsirBinding

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityScrollingAsirBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.textViewContenido.text = """
            ASIR es un ciclo formativo de grado superior que prepara a los estudiantespara trabajar administrando sistemas informáticos en red, tanto en entornos locales como en la nube. Con esta formación, los alumnos adquieren las competencias necesarias para gestionar y mantener redes de comunicación, servidores y sistemas informáticos de manera eficiente y segura.

            Los técnicos en ASIR son los responsables de asegurar el correcto funcionamiento de las infraestructuras tecnológicas en red implementando medidas de seguridad, realizando un seguimiento de los sistemas y resolviendo incidencias técnicas.
            Para trabajar como administrador de sistemas informáticos en red, hay que dominar un conjunto de competencias técnicas y blandas.

            Las primeras se centran en el desarrollo y la gestión de infraestructuras de redes y servidores, así como en el trabajo con bases de datos y sistemas web complejos. También se estudian metodologías de ciberseguridad e inteligencia, y se aprende a ejecutar auditorías técnicas de los sistemas.

            En cuanto a las habilidades blandas, una de las más importantes que se enseñan en ASIR es la capacidad de análisis y resolución de problemas, imprescindible para poder identificar y resolver las incidencias técnicas que presenta la gestión de redes. Finalmente, en esta formación también se trabajan otras habilidades imprescindibles en el entorno laboral, como las capacidades de trabajo en equipo y bajo presión o las de comunicación.
            En resumen, ASIR es una formación completa y especializada que te prepara para convertirte en un experto en la administración de sistemas informáticos en red. Si te apasiona el mundo de la informática y buscas una carrera con amplias perspectivas laborales, estudiar ASIR puede ser una excelente opción para ti. ¡No pierdas la oportunidad de adentrarte en este apasionante campo y construir un futuro exitoso!

            Esperamos que este artículo haya resuelto tus dudas sobre qué es ASIR y te haya dado información valiosa sobre esta especialidad. Si tienes alguna pregunta adicional, no dudes en dejarnos un comentario. ¿Preparado para empiezar tu camino como ASIR y asegurar tu futuro en el sector informático? Si te gusta, hazlo.
        """.trimIndent()

        binding.fabBack.setOnClickListener {
            // Volvemos a MainActivity
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }
}