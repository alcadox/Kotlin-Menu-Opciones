package com.example.ejerciciomenuopciones

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.ejerciciomenuopciones.databinding.ActivityScrollingDawBinding

class ScrollingDAW : AppCompatActivity() {
    private lateinit var binding: ActivityScrollingDawBinding

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityScrollingDawBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.textViewContenido.text = """
            El Técnico Superior en Desarrollo de Aplicaciones Web, también conocido como DAW, es un Ciclo Formativo de Grado Superior que tiene como objetivo formar a los estudiantes con los conocimientos en programación, configuración de sistemas informáticos y desarrollo web entre otras materias.

            Con el FP en Desarrollo de Aplicaciones Web, el alumno adquirirá conocimientos en HTML5, CSS3 JavaScript y PHP, aprenderá el uso de tecnologías y plataformas como Dockers, Kubernetes o Amazon Web Services. Después de finalizar el Grado Superior Desarrollo de Aplicaciones Web, nuestros alumnos comienzan su trayectoria profesional trabajando en puestos como programador web, consultor web, especialista en desarrollo de web y aplicaciones, y programador multimedia.
            El Ciclo Superior en Desarrollo de Aplicaciones Multiplataforma, también conocido como DAM, es una formación profesional que se centra en la programación de software para aplicaciones móviles o de escritorio. Además, en algunas ocasiones, los especialistas en esta área podrán dirigir sus objetivos al desarrollo de videojuegos adaptados a diferentes dispositivos digitales, uno de los ámbitos donde las empresas se están enfocando actualmente. Por otra parte, es importante conocer el acceso a la universidad desde la FP de DAM.
            El Ciclo Superior Desarrollo de Aplicaciones Web o también denominado DAW es una titulación oficial de FP que se enfoca en el desarrollo, mantenimiento e implantación de aplicaciones informáticas en diferentes entornos web, tanto en internet como en intranet y extranet. Además, muchas de las entidades en este sector buscan también un perfil que sea capaz de gestionar el posicionamiento orgánico de la web en buscadores, otra opción será acceder a la universidad desde la FP de DAW.
        """.trimIndent()

        binding.fabBack.setOnClickListener {
            // Volvemos a MainActivity
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }
}