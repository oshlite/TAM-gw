package com.example.utptam.ui.slideshow

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ListView
import androidx.fragment.app.Fragment
import com.example.utptam.R
import com.example.utptam.adapters.DiagnosisAdapter
import com.example.utptam.databinding.FragmentSlideshowBinding
import com.example.utptam.models.Diagnosis

class SlideshowFragment : Fragment() {
    private lateinit var ListViewdiagnosis: ListView
    private var _binding: FragmentSlideshowBinding? = null

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // Inflate layout untuk fragment_gallery.xml
        val rootView = inflater.inflate(R.layout.fragment_slideshow, container, false)
        ListViewdiagnosis = rootView.findViewById(R.id.list_view_diagnosis)


        val diagnosis = arrayListOf(
            Diagnosis(
                namaDiagnosis = "1. Diabetes",
                deskripsi = "Kondisi kronis yang memengaruhi cara tubuh memproses gula darah (glukosa)."
            ),
            Diagnosis(
                namaDiagnosis = "2. Hipertensi",
                deskripsi = "Tekanan darah tinggi yang dapat meningkatkan risiko penyakit jantung."
            ),
            Diagnosis(
                namaDiagnosis = "3. Asma",
                deskripsi = "Penyakit pernapasan kronis yang menyebab kesulitan bernapas dan batuk."
            ),
            Diagnosis(
                namaDiagnosis = "4. Stroke",
                deskripsi = "Kondisi saat suplai darah ke otak terganggu sehingga menyebabkan kerusakan jaringan otak."
            ),
            Diagnosis(
                namaDiagnosis = "5. Kanker Payudara",
                deskripsi = "Jenis Kanker yang berkembang pada sel sel payudara, sering terjadi pada wanita."
            )
        )

        val adapter = DiagnosisAdapter(requireContext(), diagnosis)
        ListViewdiagnosis.adapter = adapter

        return rootView
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}