package com.example.a2410501068_muhammadzhofran.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.a2410501068_muhammadzhofran.R;
import com.example.a2410501068_muhammadzhofran.DetailActivity;
import com.example.a2410501068_muhammadzhofran.adapter.FavoriteAdapter;
import com.example.a2410501068_muhammadzhofran.model.Book;
import com.example.a2410501068_muhammadzhofran.model.FavoritesManager;
import com.example.a2410501068_muhammadzhofran.util.SoundManager;

import java.util.List;

public class FavoritesFragment extends Fragment {

    private FavoriteAdapter adapter;
    private TextView tvEmpty;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_favorites, container, false);

        tvEmpty = view.findViewById(R.id.tv_empty);
        RecyclerView rvFavorites = view.findViewById(R.id.rv_favorites);
        rvFavorites.setLayoutManager(new LinearLayoutManager(getContext()));

        List<Book> favorites = FavoritesManager.getInstance().getFavorites();

        adapter = new FavoriteAdapter(getContext(), favorites, new FavoriteAdapter.OnFavoriteActionListener() {
            @Override
            public void onBookClick(Book book) {
                SoundManager.getInstance().playClickSound(requireContext());
                Intent intent = new Intent(getActivity(), DetailActivity.class);
                intent.putExtra(DetailActivity.EXTRA_BOOK, book);
                startActivity(intent);
            }

            @Override
            public void onRemoveFavorite(Book book, int position) {
                FavoritesManager.getInstance().removeFavorite(book);
                adapter.removeItem(position);
                checkEmpty(favorites);
            }
        });

        rvFavorites.setAdapter(adapter);
        checkEmpty(favorites);

        return view;
    }

    private void checkEmpty(List<Book> favorites) {
        if (favorites.isEmpty()) {
            tvEmpty.setVisibility(View.VISIBLE);
        } else {
            tvEmpty.setVisibility(View.GONE);
        }
    }
}