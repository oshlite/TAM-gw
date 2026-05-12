package com.example.navbottomj.ui.profile;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import com.example.navbottomj.R;

public class ProfileFragment extends Fragment {
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_profile, container, false);

        TextView textName = root.findViewById(R.id.text_name);
        TextView textNpm = root.findViewById(R.id.text_npm);
        TextView textEmail = root.findViewById(R.id.text_email);
        TextView textMajor = root.findViewById(R.id.text_major);
        Button logoutButton = root.findViewById(R.id.button_logout);

        textName.setText("Raihan Andi Saungnaga");
        textNpm.setText("2317051058");
        textEmail.setText("raihan.sng123@gmail.com");
        textNpm.setText("Ilmu Komputer");

        logoutButton.setOnClickListener(v ->{
            requireActivity().finishAffinity();
        });

        return root;
    }
}