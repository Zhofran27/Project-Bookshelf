package com.example.a2410501068_muhammadzhofran.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.a2410501068_muhammadzhofran.R;
import com.example.a2410501068_muhammadzhofran.DetailActivity;
import com.example.a2410501068_muhammadzhofran.adapter.BookAdapter;
import com.example.a2410501068_muhammadzhofran.model.Book;
import com.example.a2410501068_muhammadzhofran.model.DataHelper;
import com.example.a2410501068_muhammadzhofran.util.SoundManager;

import android.content.Intent;
import java.util.ArrayList;
import java.util.List;

public class SearchFragment extends Fragment {

    private BookAdapter adapter;
    private List<Book> allBooks;
    private List<Book> searchResults;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_search, container, false);

        allBooks = DataHelper.getAllBooks();
        searchResults = new ArrayList<>();

        EditText etSearch = view.findViewById(R.id.et_search);
        Button btnSearch = view.findViewById(R.id.btn_search);
        RecyclerView rvResults = view.findViewById(R.id.rv_search_results);
        TextView tvNoResult = view.findViewById(R.id.tv_no_result);

        rvResults.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new BookAdapter(getContext(), searchResults, book -> {
            SoundManager.getInstance().playClickSound(requireContext());
            Intent intent = new Intent(getActivity(), DetailActivity.class);
            intent.putExtra(DetailActivity.EXTRA_BOOK, book);
            startActivity(intent);
        }, false);
        rvResults.setAdapter(adapter);

        btnSearch.setOnClickListener(v -> {
            SoundManager.getInstance().playClickSound(requireContext());
            String query = etSearch.getText().toString().trim();

            if (query.isEmpty()) {
                Toast.makeText(getContext(), "Masukkan kata pencarian!", Toast.LENGTH_SHORT).show();
                return;
            }
            if (query.length() < 3) {
                Toast.makeText(getContext(), "Minimal 3 karakter!", Toast.LENGTH_SHORT).show();
                return;
            }

            List<Book> results = DataHelper.searchBooks(query, allBooks);
            searchResults.clear();
            searchResults.addAll(results);
            adapter.updateList(searchResults);

            if (results.isEmpty()) {
                tvNoResult.setVisibility(View.VISIBLE);
            } else {
                tvNoResult.setVisibility(View.GONE);
            }
        });

        // Hot Search Buttons
        Button btnFiction = view.findViewById(R.id.btn_fiction);
        Button btnNovel = view.findViewById(R.id.btn_novel);
        Button btnPsychology = view.findViewById(R.id.btn_psychology);

        btnFiction.setOnClickListener(v -> {
            etSearch.setText("Fiction");
            btnSearch.performClick();
        });
        btnNovel.setOnClickListener(v -> {
            etSearch.setText("Novel");
            btnSearch.performClick();
        });
        btnPsychology.setOnClickListener(v -> {
            etSearch.setText("Psychology");
            btnSearch.performClick();
        });

        return view;
    }
}