package ec.edu.istg.holaistg

import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment

class MenuActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_menu)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        if (savedInstanceState == null) {
            mostrar(ClientesFragment(), pila = false)
        }

        findViewById<Button>(R.id.btnClientes).setOnClickListener {
            mostrar(ClientesFragment())
        }
        findViewById<Button>(R.id.btnProveedores).setOnClickListener {
            mostrar(ProveedoresFragment())
        }
        findViewById<Button>(R.id.btnProductos).setOnClickListener {
            mostrar(ProductosFragment())
        }
    }

    private fun mostrar(f: Fragment, pila: Boolean = true) {
        val tx = supportFragmentManager.beginTransaction()
            .setReorderingAllowed(true)
            .replace(R.id.contenedor, f)
        if (pila) tx.addToBackStack(null)
        tx.commit()
    }
}