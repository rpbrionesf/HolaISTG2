package ec.edu.istg.holaistg

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment

class DetalleFragment : Fragment(R.layout.fragment_detalle) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        view.findViewById<TextView>(R.id.tvNombre).text = requireArguments().getString("producto")
    }
}