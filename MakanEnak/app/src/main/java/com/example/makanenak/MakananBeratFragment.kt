package com.example.makanenak

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment

class MakananBeratFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // inflate layout yang sudah kamu buat di langkah 5
        return inflater.inflate(R.layout.fragment_makanan_berat, container, false)
    }
}
