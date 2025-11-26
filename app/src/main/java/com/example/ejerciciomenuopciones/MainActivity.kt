package com.example.ejerciciomenuopciones

import android.content.Intent
import android.os.Bundle
import android.view.ContextMenu
import android.view.Menu
import android.view.MenuItem
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.example.ejerciciomenuopciones.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)

        // Registrar menú contextual en las 3 ImageView
        registerForContextMenu(binding.idVASIR)
        registerForContextMenu(binding.idVDAW)
        registerForContextMenu(binding.idVDAM)

    }

    // ---------------------------Menú de opciones (tres puntos)--------------------------
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_opciones, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.itemMenuASIR -> startActivity(Intent(this, ScrollingASIR::class.java))
            R.id.itemMenuDAW  -> startActivity(Intent(this, ScrollingDAW::class.java))
            R.id.itemMenuDAM  -> startActivity(Intent(this, ScrollingDAM::class.java))
        }
        return super.onOptionsItemSelected(item)
    }

    // -----------------------Menú contextual (pulsación larga)--------------------------------
    override fun onCreateContextMenu(menu: ContextMenu?, v: View?, menuInfo: ContextMenu.ContextMenuInfo?) {
        super.onCreateContextMenu(menu, v, menuInfo)
        menuInflater.inflate(R.menu.menu_opciones, menu)
    }

    override fun onContextItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.itemMenuASIR -> startActivity(Intent(this, ScrollingASIR::class.java))
            R.id.itemMenuDAW  -> startActivity(Intent(this, ScrollingDAW::class.java))
            R.id.itemMenuDAM  -> startActivity(Intent(this, ScrollingDAM::class.java))
        }
        return super.onContextItemSelected(item)
    }
}