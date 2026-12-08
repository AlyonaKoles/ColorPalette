package ru.alyona.palette

import android.graphics.drawable.GradientDrawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView

class ShadeAdapter(private val onShadeClick: (Shade) -> Unit) :
    ListAdapter<Shade, ShadeAdapter.ShadeViewHolder>(ShadeDiff) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ShadeViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_shade, parent, false)
        return ShadeViewHolder(view)
    }

    override fun onBindViewHolder(holder: ShadeViewHolder, position: Int) {
        holder.bind(getItem(position), onShadeClick)
    }

    class ShadeViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val swatch = itemView.findViewById<View>(R.id.swatch)
        private val name = itemView.findViewById<TextView>(R.id.shade_name)
        private val hex = itemView.findViewById<TextView>(R.id.shade_hex)

        private val swatchBackground = GradientDrawable().apply {
            cornerRadius = 12f * itemView.resources.displayMetrics.density
        }

        init {
            swatch.background = swatchBackground
        }

        fun bind(shade: Shade, onShadeClick: (Shade) -> Unit) {
            name.text = shade.name
            hex.text = shade.hex
            swatchBackground.setColor(shade.color)
            itemView.setOnClickListener { onShadeClick(shade) }
        }
    }

    private object ShadeDiff : DiffUtil.ItemCallback<Shade>() {
        override fun areItemsTheSame(oldItem: Shade, newItem: Shade) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Shade, newItem: Shade) = oldItem == newItem
    }
}
