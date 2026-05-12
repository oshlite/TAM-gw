package com.example.makanenak

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment

class MinumanSegarFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // inflate layout yang sudah kita buat (fragment_minuman_segar.xml)
        return inflater.inflate(R.layout.fragment_minuman_segar, container, false)
    }
}
