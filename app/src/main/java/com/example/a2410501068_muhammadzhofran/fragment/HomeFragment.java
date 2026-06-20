package com.example.a2410501068_muhammadzhofran.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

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

import java.util.List;

public class HomeFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        List<Book> allBooks = DataHelper.getAllBooks();
        Book featuredBook = allBooks.get(0);

        // Featured Book
        ImageView imgFeatured = view.findViewById(R.id.img_featured);
        TextView tvFeaturedTitle = view.findViewById(R.id.tv_featured_title);
        TextView tvFeaturedAuthor = view.findViewById(R.id.tv_featured_author);
        Button btnStartReading = view.findViewById(R.id.btn_start_reading);

        imgFeatured.setImageResource(featuredBook.getImage());
        tvFeaturedTitle.setText(featuredBook.getTitle());
        tvFeaturedAuthor.setText(featuredBook.getAuthor());

        btnStartReading.setOnClickListener(v -> {
            SoundManager.getInstance().playClickSound(requireContext());
            openDetail(featuredBook);
        });

        // Trending RecyclerView horizontal
        RecyclerView rvTrending = view.findViewById(R.id.rv_trending);
        rvTrending.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        BookAdapter trendingAdapter = new BookAdapter(getContext(), allBooks.subList(0, 5), book -> {
            SoundManager.getInstance().playClickSound(requireContext());
            openDetail(book);
        }, true);
        rvTrending.setAdapter(trendingAdapter);

        // Recommended RecyclerView horizontal
        RecyclerView rvRecommended = view.findViewById(R.id.rv_recommended);
        rvRecommended.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        BookAdapter recommendedAdapter = new BookAdapter(getContext(), allBooks.subList(5, 10), book -> {
            SoundManager.getInstance().playClickSound(requireContext());
            openDetail(book);
        }, true);
        rvRecommended.setAdapter(recommendedAdapter);

        return view;
    }

    private void openDetail(Book book) {
        Intent intent = new Intent(getActivity(), DetailActivity.class);
        intent.putExtra(DetailActivity.EXTRA_BOOK, book);
        startActivity(intent);
    }
}