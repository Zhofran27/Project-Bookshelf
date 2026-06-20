package com.example.a2410501068_muhammadzhofran.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.a2410501068_muhammadzhofran.R;

public class AboutFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_about, container, false);

        ImageView imgProfile = view.findViewById(R.id.img_profile);
        TextView tvNama = view.findViewById(R.id.tv_nama);
        TextView tvNim = view.findViewById(R.id.tv_nim);
        TextView tvKelas = view.findViewById(R.id.tv_kelas);
        TextView tvAppName = view.findViewById(R.id.tv_app_name);
        TextView tvDescription = view.findViewById(R.id.tv_app_description);

        imgProfile.setImageResource(R.drawable.profile);

        tvNama.setText("Muhammad Zhofran");
        tvNim.setText("NIM: 2410501068");
        tvKelas.setText("Kelas: B");
        tvAppName.setText("BookShelf - Modern Book Catalog");
        tvDescription.setText("Aplikasi katalog buku modern dengan tampilan elegan dark theme. " +
                "Temukan, simpan, dan jelajahi koleksi buku favoritmu dengan mudah dan nyaman.");

        return view;
    }
}