package ec.edu.istg.holaistg

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ContactoAdapter(
    private val datos: List<Contacto>,
    private val alTocar: (Contacto) -> Unit,
    private val alMantener: (Contacto) -> Unit
) : RecyclerView.Adapter<ContactoAdapter.VH>() {

    class VH(v: View) : RecyclerView.ViewHolder(v) {
        val nombre: TextView = v.findViewById(R.id.tvNombre)
        val telefono: TextView = v.findViewById(R.id.tvTelefono)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_contacto, parent, false)
        return VH(v)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val c = datos[position]
        holder.nombre.text = c.nombre
        holder.telefono.text = c.telefono
        holder.itemView.setOnClickListener { alTocar(c) }
        holder.itemView.setOnLongClickListener {
            alMantener(c)
            true
        }
    }

    override fun getItemCount() = datos.size
}