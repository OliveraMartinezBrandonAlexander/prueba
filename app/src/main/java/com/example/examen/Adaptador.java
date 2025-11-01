package com.example.examen;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.zip.Inflater;

public class Adaptador extends BaseAdapter {

    Context contexto;
    String numeroImagen[];
    String tituloImagen[];
    int idImagen[];
    LayoutInflater inflater;

    public Adaptador(Context contexto, String[] numeroImagen, String[] tituloImagen, int[] idImagen) {
        this.contexto = contexto;
        this.numeroImagen = numeroImagen;
        this.tituloImagen = tituloImagen;
        this.idImagen = idImagen;
        this.inflater = LayoutInflater.from(contexto);
    }

    @Override
    public int getCount() {
        return numeroImagen.length;
    }

    @Override
    public Object getItem(int position) {
        return null;
    }

    @Override
    public long getItemId(int position) {
        return 0;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        convertView = inflater.inflate(R.layout.basurita,null);

        TextView texto1 = convertView.findViewById(R.id.textview);
        TextView texto2 = convertView.findViewById(R.id.textview2);
        ImageView imagen = convertView.findViewById(R.id.imagen);

        texto1.setText(numeroImagen[position]);
        texto2.setText(tituloImagen[position]);
        imagen.setImageResource(idImagen[position]);

        return convertView;
    }
}
