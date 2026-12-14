package ec.edu.istg.holaistg

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ContactosActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_contactos)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val rv = findViewById<RecyclerView>(R.id.rvContactos)
        rv.layoutManager = LinearLayoutManager(this)
        rv.adapter = ContactoAdapter(
            datos = Agenda.contactos,
            alTocar = { c ->
                val intentMarcador = Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + c.telefono))
                startActivity(intentMarcador)
            },
            alMantener = { c ->
                val textoCompartir = "${c.nombre} - ${c.telefono}"
                val intentEnviar = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_TEXT, textoCompartir)
                }
                startActivity(Intent.createChooser(intentEnviar, getString(R.string.compartir_con)))
            }
        )

        val btnMapa = findViewById<Button>(R.id.btnMapa)
        btnMapa.setOnClickListener {
            abrirMapaISTG()
        }
    }

    private fun abrirMapaISTG() {
        val direccion = Uri.encode("Instituto Superior Tecnológico Guayaquil")
        val intentMapa = Intent(Intent.ACTION_VIEW, Uri.parse("geo:0,0?q=$direccion"))
        try {
            startActivity(intentMapa)
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(this, R.string.sin_app, Toast.LENGTH_SHORT).show()
        }
    }
}