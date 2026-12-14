package ec.edu.istg.holaistg

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class ProductosFragment : Fragment(R.layout.fragment_productos) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val contenedor = view.findViewById<LinearLayout>(R.id.lista)
        contenedor.removeAllViews()

        Datos.productos.forEach { nombre ->
            val b = Button(requireContext()).apply { text = nombre }
            b.setOnClickListener {
                findNavController().navigate(
                    R.id.action_productos_to_detalle,
                    bundleOf("producto" to nombre)
                )
            }
            contenedor.addView(b)
        }
        Log.d("FRAG", "Productos: onViewCreated")
    }

    override fun onDestroyView() {
        super.onDestroyView()
        Log.d("FRAG", "Productos: onDestroyView")
    }
}
