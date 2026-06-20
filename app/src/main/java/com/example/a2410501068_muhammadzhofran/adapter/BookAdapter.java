package com.example.a2410501068_muhammadzhofran.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.a2410501068_muhammadzhofran.R;
import com.example.a2410501068_muhammadzhofran.model.Book;

import java.util.List;

public class BookAdapter extends RecyclerView.Adapter<BookAdapter.BookViewHolder> {

    public interface OnBookClickListener {
        void onBookClick(Book book);
    }

    private Context context;
    private List<Book> books;
    private OnBookClickListener listener;
    private boolean isHorizontal;

    public BookAdapter(Context context, List<Book> books, OnBookClickListener listener, boolean isHorizontal) {
        this.context = context;
        this.books = books;
        this.listener = listener;
        this.isHorizontal = isHorizontal;
    }

    @NonNull
    @Override
    public BookViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        if (isHorizontal) {
            view = LayoutInflater.from(context).inflate(R.layout.item_book_horizontal, parent, false);
        } else {
            view = LayoutInflater.from(context).inflate(R.layout.item_book, parent, false);
        }
        return new BookViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BookViewHolder holder, int position) {
        Book book = books.get(position);
        holder.imgCover.setImageResource(book.getImage());
        if (holder.tvTitle != null) holder.tvTitle.setText(book.getTitle());
        if (holder.tvAuthor != null) holder.tvAuthor.setText(book.getAuthor());

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onBookClick(book);
        });
    }

    @Override
    public int getItemCount() {
        return books.size();
    }

    public void updateList(List<Book> newList) {
        this.books = newList;
        notifyDataSetChanged();
    }

    static class BookViewHolder extends RecyclerView.ViewHolder {
        ImageView imgCover;
        TextView tvTitle, tvAuthor;

        BookViewHolder(@NonNull View itemView) {
            super(itemView);
            imgCover = itemView.findViewById(R.id.img_cover);
            tvTitle = itemView.findViewById(R.id.tv_title);
            tvAuthor = itemView.findViewById(R.id.tv_author);
        }
    }
}