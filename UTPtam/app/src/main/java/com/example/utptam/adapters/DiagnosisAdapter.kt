package com.example.utptam.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView
import com.example.utptam.R
import com.example.utptam.models.Diagnosis

class DiagnosisAdapter(context: Context, diagnosisList: List<Diagnosis>) :
    ArrayAdapter<Diagnosis>(context, 0, diagnosisList){
    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val diagnosis = getItem(position)
        val view = convertView ?: LayoutInflater.from(context).inflate(R.layout.list_item_diagnosis, parent, false)

        val tvDiagnosis = view.findViewById<TextView>(R.id.namaDiagnosis)
        val tvDeskripsi = view.findViewById<TextView>(R.id.deskripsi)

        tvDiagnosis.text = diagnosis?.namaDiagnosis
        tvDeskripsi.text = diagnosis?.deskripsi

        return view
    }
    }
