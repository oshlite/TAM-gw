package com.example.utptam.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView
import com.example.utptam.R
import com.example.utptam.models.Pasien

class PasienAdapter(context: Context, pasien: List<Pasien>) :
    ArrayAdapter<Pasien>(context, 0, pasien) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val patient = getItem(position)
        val view = convertView ?: LayoutInflater.from(context).inflate(R.layout.list_item_pasien, parent, false)

        val tvNama = view.findViewById<TextView>(R.id.tvNama)
        val tvumurGender = view.findViewById<TextView>(R.id.tvumurGender)
        val tvRiwayat = view.findViewById<TextView>(R.id.tvRiwayat)
        val tvRuangan = view.findViewById<TextView>(R.id.tvRuangan)

        tvNama.text = "Nama: ${patient?.name}"
        tvumurGender.text = "Umur: ${patient?.age} Tahun\nJenis Kelamin: ${patient?.gender}"
        tvRiwayat.text = "Riwayat: ${patient?.history}"
        tvRuangan.text = "No. Ruangan: ${patient?.room}"

        return view

    }
}
