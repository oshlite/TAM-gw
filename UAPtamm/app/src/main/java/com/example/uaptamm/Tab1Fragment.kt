package com.example.uaptamm

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class Tab1Fragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View = inflater.inflate(R.layout.fragment_tab1, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val items = List(6) { "Title ${it + 1}" }
        val adapter = SquareAdapter(items)

        arrayOf(
            R.id.recyclerSection1,
            R.id.recyclerSection2,
            R.id.recyclerSection3
        ).forEach { id ->
            view.findViewById<RecyclerView>(id).apply {
                layoutManager = GridLayoutManager(context, 2)
                this.adapter = adapter
            }
        }
    }

    class SquareAdapter(private val data: List<String>) :
        RecyclerView.Adapter<SquareAdapter.VH>() {

        inner class VH(item: View) : RecyclerView.ViewHolder(item) {
            private val img: ImageView = item.findViewById(R.id.imgCover)
            private val title: TextView = item.findViewById(R.id.tvTitle)
            fun bind(text: String) {
                title.text = text
                // Glide/Picasso load here bila perlu
            }
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
            VH(LayoutInflater.from(parent.context)
                .inflate(R.layout.item_square, parent, false))

        override fun onBindViewHolder(holder: VH, position: Int) =
            holder.bind(data[position])

        override fun getItemCount() = data.size
    }
}
