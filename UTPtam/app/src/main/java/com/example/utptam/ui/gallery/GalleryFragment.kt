package com.example.utptam.ui.gallery

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ListView
import com.example.utptam.R
import com.example.utptam.models.Pasien
import com.example.utptam.adapters.PasienAdapter

class GalleryFragment : Fragment() {

    private lateinit var listViewpasien: ListView

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate layout untuk fragment_gallery.xml
        val rootView = inflater.inflate(R.layout.fragment_gallery, container, false)
        listViewpasien = rootView.findViewById(R.id.list_view_pasien)

        val pasien = arrayListOf(
            Pasien("Bejo", 35, "Laki-laki", "Diabetes, Hipertensi", "101A"),
            Pasien("Maria Santika", 42, "Perempuan", "Asma, Alergi Debu", "203B"),
            Pasien("Agus Pratama", 50, "Laki-laki", "Stroke Ringan", "305C"),
            Pasien("Siti Aisyah",29,"Perempuan","Anemia","407D")
        )

        val adapter = PasienAdapter(requireContext(), pasien)
        listViewpasien.adapter = adapter

        return rootView
    }
}
