package com.example.utptammm

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment

class TabFragment1 : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_tab1, container, false)

        // You can initialize your UI components here
        val textViewTitle: TextView = view.findViewById(R.id.textViewTitle)
        textViewTitle.text = "Tab Text 1"

        // Additional view initialization can go here

        return view
    }
}
