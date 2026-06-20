package com.example.a2410501068_muhammadzhofran;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.a2410501068_muhammadzhofran.model.Book;
import com.example.a2410501068_muhammadzhofran.model.FavoritesManager;
import com.example.a2410501068_muhammadzhofran.util.SoundManager;

public class DetailActivity extends AppCompatActivity {

    public static final String EXTRA_BOOK = "extra_book";
    private MediaPlayer mediaPlayer;
    private boolean isPlaying = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        Book book = (Book) getIntent().getSerializableExtra(EXTRA_BOOK);
        if (book == null) {
            finish();
            return;
        }

        ImageView imgCover = findViewById(R.id.img_cover_detail);
        TextView tvTitle = findViewById(R.id.tv_title_detail);
        TextView tvAuthor = findViewById(R.id.tv_author_detail);
        TextView tvGenre = findViewById(R.id.tv_genre_detail);
        TextView tvRating = findViewById(R.id.tv_rating_detail);
        TextView tvDescription = findViewById(R.id.tv_description_detail);
        Button btnFavorite = findViewById(R.id.btn_add_favorite);
        ImageView btnBack = findViewById(R.id.btn_back);
        ImageButton btnPlayPause = findViewById(R.id.btn_play_pause);

        imgCover.setImageResource(book.getImage());
        tvTitle.setText(book.getTitle());
        tvAuthor.setText(book.getAuthor());
        tvGenre.setText(book.getGenre());
        tvRating.setText(String.format("★ %.1f", book.getRating()));
        tvDescription.setText(book.getDescription());

        updateFavoriteButton(btnFavorite, book);

        // Play musik otomatis
        playMusic(book.getMusic());

        // Tombol Play/Pause
        btnPlayPause.setOnClickListener(v -> {
            if (isPlaying) {
                pauseMusic();
                btnPlayPause.setImageResource(android.R.drawable.ic_media_play);
            } else {
                resumeMusic();
                btnPlayPause.setImageResource(android.R.drawable.ic_media_pause);
            }
        });

        btnFavorite.setOnClickListener(v -> {
            SoundManager.getInstance().playClickSound(this);
            FavoritesManager fm = FavoritesManager.getInstance();
            if (fm.isFavorite(book)) {
                fm.removeFavorite(book);
                Toast.makeText(this, "Dihapus dari Favorit", Toast.LENGTH_SHORT).show();
            } else {
                fm.addFavorite(book);
                Toast.makeText(this, "Ditambahkan ke Favorit ⭐", Toast.LENGTH_SHORT).show();
            }
            updateFavoriteButton(btnFavorite, book);
        });

        btnBack.setOnClickListener(v -> {
            SoundManager.getInstance().playClickSound(this);
            onBackPressed();
        });
    }

    private void playMusic(int musicRes) {
        try {
            if (mediaPlayer != null) {
                mediaPlayer.release();
            }
            mediaPlayer = MediaPlayer.create(this, musicRes);
            if (mediaPlayer != null) {
                mediaPlayer.setLooping(true);
                mediaPlayer.start();
                isPlaying = true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void pauseMusic() {
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            mediaPlayer.pause();
            isPlaying = false;
        }
    }

    private void resumeMusic() {
        if (mediaPlayer != null && !mediaPlayer.isPlaying()) {
            mediaPlayer.start();
            isPlaying = true;
        }
    }

    private void updateFavoriteButton(Button btn, Book book) {
        if (FavoritesManager.getInstance().isFavorite(book)) {
            btn.setText("✓ Sudah di Favorit");
        } else {
            btn.setText("⭐ Tambah ke Favorit");
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        pauseMusic();
    }

    @Override
    protected void onResume() {
        super.onResume();
        resumeMusic();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
        SoundManager.getInstance().release();
    }
}