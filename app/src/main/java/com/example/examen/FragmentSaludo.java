package com.example.examen;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

public class FragmentSaludo extends Fragment implements View.OnClickListener {


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View vistita = inflater.inflate(R.layout.fragment_saludo, container, false);

        Button saludo = vistita.findViewById(R.id.saludobtn);
        saludo.setOnClickListener(this);
        return vistita;
    }

    @Override
    public void onClick(View v) {
        Toast.makeText(getContext(), "Holaaa", Toast.LENGTH_SHORT).show();
    }
}