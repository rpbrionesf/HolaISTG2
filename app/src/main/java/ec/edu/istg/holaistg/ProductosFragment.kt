package ec.edu.istg.holaistg

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment

class ProductosFragment : Fragment(R.layout.fragment_productos) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        view.findViewById<TextView>(R.id.tvLista).text = Datos.productos.joinToString("\n")
        Log.d("FRAG", "Productos: onViewCreated")
    }

    override fun onDestroyView() {
        super.onDestroyView()
        Log.d("FRAG", "Productos: onDestroyView")
    }
}