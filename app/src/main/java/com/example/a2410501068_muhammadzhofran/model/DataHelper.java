package com.example.a2410501068_muhammadzhofran.model;

import com.example.a2410501068_muhammadzhofran.R;
import java.util.ArrayList;
import java.util.List;

public class DataHelper {

    public static List<Book> getAllBooks() {
        List<Book> books = new ArrayList<>();

        books.add(new Book(1, "The Shadow of the Wind", "Carlos Ruiz Zafón",
                "Sebuah misteri gelap di Barcelona pasca perang. Daniel menemukan novel misterius di perpustakaan rahasia dan mengungkap rahasia kelam tentang cinta dan perang.",
                R.drawable.cover1, "Mystery", 4.8f, R.raw.music_1));

        books.add(new Book(2, "Atomic Habits", "James Clear",
                "Buku revolusioner tentang bagaimana kebiasaan kecil bisa menghasilkan perubahan luar biasa dalam hidup kamu.",
                R.drawable.cover2, "Self-Help", 4.9f, R.raw.music_2));

        books.add(new Book(3, "Dune", "Frank Herbert",
                "Epic fiksi ilmiah tentang Paul Atreides yang menguasai planet gurun Arrakis. Kisah politik, agama, dan ekologi yang memukau.",
                R.drawable.cover3, "Sci-Fi", 4.7f, R.raw.music_3));

        books.add(new Book(4, "The Midnight Library", "Matt Haig",
                "Di antara hidup dan mati ada sebuah perpustakaan. Setiap buku memberi kesempatan untuk mencoba kehidupan lain yang bisa kamu jalani.",
                R.drawable.cover4, "Fiction", 4.6f, R.raw.music_4));

        books.add(new Book(5, "Project Hail Mary", "Andy Weir",
                "Ryland Grace terbangun sendirian jauh dari Bumi tanpa ingatan. Misi terakhir untuk menyelamatkan umat manusia dimulai.",
                R.drawable.cover5, "Sci-Fi", 4.9f, R.raw.music_5));

        books.add(new Book(6, "The Psychology of Money", "Morgan Housel",
                "Pelajaran abadi tentang kekayaan, keserakahan, dan kebahagiaan. Sukses finansial bukan soal pengetahuan, tapi soal perilaku.",
                R.drawable.cover1, "Psychology", 4.7f, R.raw.music_1));

        books.add(new Book(7, "It Ends with Us", "Colleen Hoover",
                "Novel berani dan mengharukan tentang realita kekerasan dalam hubungan dan kekuatan untuk memutus siklus tersebut.",
                R.drawable.cover2, "Novel", 4.5f, R.raw.music_2));

        books.add(new Book(8, "Sapiens", "Yuval Noah Harari",
                "Sejarah singkat umat manusia dari Zaman Batu hingga kini. Bagaimana biologi dan sejarah mendefinisikan kita sebagai manusia.",
                R.drawable.cover3, "History", 4.8f, R.raw.music_3));

        books.add(new Book(9, "The Alchemist", "Paulo Coelho",
                "Kisah mistis tentang Santiago, seorang gembala muda yang melakukan perjalanan dari Spanyol ke Mesir untuk menemukan harta karun.",
                R.drawable.cover4, "Fiction", 4.6f, R.raw.music_4));

        books.add(new Book(10, "Think and Grow Rich", "Napoleon Hill",
                "Setelah mempelajari 500 orang kaya, Hill merangkum prinsip sukses mereka. Panduan klasik menuju kebebasan finansial.",
                R.drawable.cover5, "Self-Help", 4.5f, R.raw.music_5));

        return books;
    }

    public static List<Book> searchBooks(String query, List<Book> allBooks) {
        List<Book> result = new ArrayList<>();
        String lower = query.toLowerCase();
        for (Book b : allBooks) {
            if (b.getTitle().toLowerCase().contains(lower) ||
                    b.getAuthor().toLowerCase().contains(lower) ||
                    b.getGenre().toLowerCase().contains(lower)) {
                result.add(b);
            }
        }
        return result;
    }
}