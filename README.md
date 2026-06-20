# Project Bookshelf

## Informasi Project
- **Nama Project** : Project Bookshelf  
- **Deskripsi** : Aplikasi Desktop untuk Manajemen Koleksi Buku  
- **Bahasa Pemrograman** : Java  

---

## Tema 
Manajemen Koleksi Buku - Katalog Buku Personal

Aplikasi desktop yang memungkinkan pengguna mengelola koleksi buku pribadi, melacak kemajuan membaca, mencari buku berdasarkan berbagai kriteria, memberikan rating, dan melihat statistik koleksi.

---

## Tech Stack

- **Language** : Java
- **Build Tool** : Maven 3.6.0+
- **JDK** : Java 11+
- **Database** : H2 Database (embedded)
- **Testing** : JUnit 5, Mockito
- **Logging** : Log4j 2
- **JSON Processing** : Jackson
- **GUI** : JavaFX atau Swing (jika digunakan)

---

## Cara Menjalankan

### 1. Clone Repository
```bash
git clone https://github.com/Zhofran27/Project-Bookshelf.git
```

### 2. Masuk Ke Folder Project
```bash
cd Project-Bookshelf
```

### 3. Install Dependencies
```bash
mvn clean install
```

### 4. Jalankan Aplikasi
```bash
mvn spring-boot:run
```

Atau kompilasi dan jalankan langsung:
```bash
mvn compile
mvn exec:java -Dexec.mainClass="com.bookshelf.Main"
```

---

## Fitur Utama

- ✅ **Manajemen Buku** : Tambah, edit, dan hapus buku dari koleksi
- ✅ **Pelacakan Kemajuan** : Monitor status dan progress membaca buku
- ✅ **Pencarian & Filter** : Cari buku berdasarkan judul, penulis, genre, dll
- ✅ **Sistem Rating** : Berikan rating dan review untuk setiap buku
- ✅ **Statistik Koleksi** : Lihat insight dan statistik koleksi buku
- ✅ **Penyimpanan Data** : Data tersimpan secara persisten di database lokal

---

## Struktur Project

```
Project-Bookshelf/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── bookshelf/
│   │   │           ├── Main.java
│   │   │           ├── model/
│   │   │           │   └── Book.java
│   │   │           ├── service/
│   │   │           │   └── BookManager.java
│   │   │           ├── repository/
│   │   │           │   └── BookRepository.java
│   │   │           └── util/
│   │   └── resources/
│   │       ├── application.properties
│   │       └── db/schema.sql
│   └── test/
│       └── java/
│           └── com/
│               └── bookshelf/
│                   └── service/
│                       └── BookManagerTest.java
├── pom.xml
├── README.md
└── .gitignore
```

---

## Konfigurasi

### application.properties

Buat atau modifikasi file `src/main/resources/application.properties`:

```properties
# Application Configuration
app.name=Project Bookshelf
app.version=1.0.0
app.author=Zhofran

# Database Configuration
db.driver=org.h2.Driver
db.url=jdbc:h2:./bookshelf_db
db.username=sa
db.password=

# Logging
logging.level=INFO
logging.file=logs/bookshelf.log
```

---

## State Management & Arsitektur

Aplikasi ini menggunakan pola MVC (Model-View-Controller) dengan pemisahan yang jelas antara:

- **Model** : Representasi data (Book, Author, Genre)
- **Service** : Logika bisnis (BookManager, BookService)
- **Repository** : Akses data ke database
- **View** : UI untuk interaksi pengguna

---

## Contoh Penggunaan

```java
// Membuat buku baru
Book book = new Book("The Great Gatsby", "F. Scott Fitzgerald", 180);
book.setGenre("Fiction");
book.setRating(5);

// Menambahkan ke koleksi
BookManager manager = new BookManager();
manager.addBook(book);

// Mencari buku
List<Book> results = manager.searchByTitle("Gatsby");

// Update progress membaca
book.setCurrentPage(100);
book.setStatus(ReadingStatus.IN_PROGRESS);
manager.updateBook(book);

// Mendapatkan statistik
Statistics stats = manager.getStatistics();
System.out.println("Total Buku: " + stats.getTotalBooks());
System.out.println("Rata-rata Rating: " + stats.getAverageRating());
```

---

## Testing

Jalankan unit test:

```bash
mvn test
```

Untuk test dengan coverage:

```bash
mvn jacoco:report
```

---

## Daftar Referensi

- Java Documentation: https://docs.oracle.com/javase/
- Maven Documentation: https://maven.apache.org/guides/
- H2 Database: http://www.h2database.com/
- Jackson JSON: https://github.com/FasterXML/jackson
- Log4j 2: https://logging.apache.org/log4j/2.x/
- JUnit 5: https://junit.org/junit5/docs/current/user-guide/
- Stack Overflow - Java Collections: https://stackoverflow.com/questions/tagged/java+collections
- Baeldung Java Tutorials: https://www.baeldung.com/java-tutorial

---

## Kontribusi

Kami menerima kontribusi! Silakan ikuti langkah berikut:

1. **Fork Repository** : Klik tombol fork di GitHub
2. **Buat Branch** : `git checkout -b feature/fitur-baru`
3. **Buat Perubahan** : Implementasikan fitur atau perbaikan
4. **Tulis Test** : Pastikan kode Anda teruji dengan baik
5. **Commit** : `git commit -m 'Tambah fitur baru'`
6. **Push** : `git push origin feature/fitur-baru`
7. **Buat Pull Request** : Ajukan PR untuk review

---

## Refleksi Pengerjaan

Selama pengembangan aplikasi Project Bookshelf, terdapat beberapa tantangan yang memberikan pelajaran berharga:

**Tantangan Pertama**: Setup koneksi database H2 dengan Maven memerlukan konfigurasi yang tepat di pom.xml. Awalnya terjadi konflik dengan dependency management yang menyebabkan database tidak terbaca dengan benar.

**Tantangan Kedua**: Implementasi pattern Observer untuk notifikasi update koleksi cukup kompleks saat diterapkan dengan multiple listeners. Perlu pemahaman mendalam tentang lifecycle object dalam Java.

**Tantangan Ketiga**: Menangani concurrent access ke database ketika user melakukan operasi tambah/edit/hapus secara bersamaan memerlukan implementasi proper locking mechanism dan transaction management.

**Pembelajaran Utama**: Pentingnya pemisahan concern antara layer (Model, Service, Repository), testing yang matang untuk mencegah regresi, dan dokumentasi kode yang jelas untuk maintainability jangka panjang.

---

## License

Proyek ini dilisensikan di bawah MIT License - lihat file [LICENSE](LICENSE) untuk detail.

---

## Support & Kontak

Untuk pertanyaan atau dukungan:
- 📧 Buka issue di [GitHub Issues](https://github.com/Zhofran27/Project-Bookshelf/issues)
- 💬 Mulai diskusi di [GitHub Discussions](https://github.com/Zhofran27/Project-Bookshelf/discussions)

---

**Happy Reading! 📚**
