# Program Manajemen Tugas & Deadline Tracker
- **Nama**  : Muhammad Haarith An'amta
- **NIM**   : L0125108
- **Kelas** : C

## Deskripsi Program
Program ini adalah aplikasi desktop berbasis **JavaFX** untuk mencatat, mengelola, dan memantau daftar tugas kuliah beserta deadlinenya. Data tugas ditampilkan secara interaktif menggunakan komponen `TableView` dan disimpan secara permanen ke dalam file `data_tugas.csv`.

## Fitur Utama
1. **CRUD Data Tugas**: Menambah tugas baru, menampilkan daftar tugas dalam tabel, memperbarui data tugas yang dipilih, serta menghapus tugas.
2. **Pencarian Data**: Menyaring daftar tugas berdasarkan kata kunci judul tugas atau kode mata kuliah.
3. **Penyimpanan CSV**: Menyimpan seluruh perubahan data ke file `data_tugas.csv` dan memuatnya kembali secara otomatis saat aplikasi dibuka.

## Penerapan Materi
- **Java GUI (JavaFX)**: Antarmuka pengguna menggunakan `Stage`, `Scene`, `TableView`, `TextField`, `ComboBox`, `DatePicker`, `Button`, dan `Alert`.
- **Collections**: Menggunakan `ArrayList<Tugas>` untuk mengelola kumpulan objek tugas di memori dan `ObservableList<Tugas>` untuk sinkronisasi data pada `TableView`.
- **File I/O Operation**: Menggunakan `BufferedWriter` dan `BufferedReader` pada kelas `FileCsv` untuk menulis dan membaca data dari file `data_tugas.csv`.
- **Java Exception Handling**: Menggunakan blok `try-catch` untuk menangani `IOException` saat operasi baca/tulis file serta validasi input kosong agar program tidak berhenti mendadak.
- **String Operation**: Menggunakan `trim()`, `toUpperCase()`, `replace()`, `contains()`, dan `split(",")` untuk normalisasi kode mata kuliah, pencarian data, serta pemrosesan format CSV.

## Screenshot Aplikasi

### 1. Tampilan Utama & Daftar Tugas
![Tampilan Utama Aplikasi](screenshots/Screenshot 2026-12-04 181207.png)

### 2. Fitur Mencari Data
![Fitur Pencarian Data](screenshots/Screenshot 2026-12-04 182053.png)

### 3. Fitur Menambahkan Data ke CSV
![Fitur Tambah Data CSV](screenshots/Screenshot 2026-12-04 181428.png)