package com.example.ejerciciomenuopciones

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.ejerciciomenuopciones.databinding.ActivityScrollingDamBinding

class ScrollingDAM : AppCompatActivity() {
    private lateinit var binding: ActivityScrollingDamBinding

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityScrollingDamBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.textViewContenido.text = """
            El ciclo superior de Formación Profesional de Desarrollo de Aplicaciones Multiplataforma es conocido como DAM y consiste en el desarrollo de aplicaciones informáticas en diferentes entornos tanto móviles como para ordenadores.

            Pero puede que explicado así sigas sin entender muy bien en qué consiste estudiar DAM. En este ciclo de fp estudiarás temas de tanta actualidad como sistemas informáticos, bases de datos, programación en diferentes dispositivos y lenguajes, desarrollo de interfaces, implantación de ERPs, etc. Y lo más importante es que al finalizar tus estudios serás capaz de programar aplicaciones móviles o de escritorio. Las famosas APPs. 
            Si decimos que un graduado en DAM es experto en desarrollar aplicaciones tanto para móviles como para ordenadores, un técnico superior en DAW es el acrónimo de Desarrollador de Aplicaciones Web. Por tanto, los titulados en este ciclo superior son expertos en programar webs y desarrollar aplicaciones en entornos web.

            Como ves, ambas ramas son muy parecidas e incluso complementarias y tienen muchas asignaturas en común. Aún así, son titulaciones diferentes para que los alumnos obtengan un grado muy alto de especialización en su conocimiento. De tal manera, que cuando un estudiante completa cualquiera de estos dos ciclos tiene conocimientos suficientes para programar APPs y salir al mercado laboral.

            Si te gusta el mundillo de la programación y estás pensando estudiar DAM o DAW, es buena idea que consideres una de estas opciones aún más especializadas en un área concreta.

            Quizás tengas dudas sobre las diferencias entre alguno de los ciclos. Si quieres, uno de nuestros asesores puede informarte con todo detalle para que puedas elegir con fundamento. Accede a una consulta gratuita y sin compromiso con uno de nuestros expertos.
        """.trimIndent()

        binding.fabBack.setOnClickListener {
            // Volvemos a MainActivity
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }
}