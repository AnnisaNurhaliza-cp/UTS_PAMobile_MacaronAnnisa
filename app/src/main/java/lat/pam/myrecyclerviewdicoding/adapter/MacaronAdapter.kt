package lat.pam.myrecyclerviewdicoding.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import lat.pam.myrecyclerviewdicoding.R
import lat.pam.myrecyclerviewdicoding.model.Macaron

class MacaronAdapter(
    private val macaronList: List<Macaron>,
    private val onItemClick: (macaron: Macaron) -> Unit
) : RecyclerView.Adapter<MacaronAdapter.ViewHolder>() {

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imageMacaron: ImageView = itemView.findViewById(R.id.imageMacaron)
        val nameMacaron: TextView = itemView.findViewById(R.id.nameMacaron)
        val priceMacaron: TextView = itemView.findViewById(R.id.priceMacaron)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_macaron, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val macaron = macaronList[position]
        holder.nameMacaron.text = macaron.name
        holder.priceMacaron.text = macaron.price
        holder.imageMacaron.setImageResource(macaron.imageResId)

        holder.itemView.setOnClickListener {
            onItemClick(macaron)
        }
    }

    override fun getItemCount(): Int = macaronList.size
}
