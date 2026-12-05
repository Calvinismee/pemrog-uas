## C. Sistem Analisis Penjualan E-Commerce

| Limit | Value |
| :---- | :---- |
| Time limit | 2 s |
| Memory limit | 256 MB |

### Deskripsi

Sebuah toko online ingin menganalisis data transaksi harian mereka. Anda diminta untuk membangun sistem sederhana yang dapat mengelompokkan transaksi, menghitung total pendapatan, dan memberikan diskon otomatis pada kategori produk tertentu. Sistem dibangun menggunakan paradigma functional dan object oritented menggunakan Scala.

### Persyaratan

- **Pemodelan Data (Konsep OOP)**: buatlah sebuah **Case Class** bernama **Transaksi**yang memiliki atribut: id (String), namaProduk (String), jumlah (Int), hargaSatuan (Double), dan kategori (String).
- **Logika Bisnis** : buatlah sebuah **Object**Scala bernama **Penjualan**yang memiliki metode-metode berikut:
  - **hitungTotal(daftar: List[Transaksi]): Double** untuk menghitung total seluruh pendapatan dari daftar transaksi (jumlah * hargaSatuan).
  - **filterKategori(daftar: List[Transaksi], kat: String): List[Transaksi]** untuk menyaring daftar transaksi hanya untuk kategori tertentu menggunakan HOF filter.
  - **beriDiskonElektronik(daftar: List[Transaksi]): List[Transaksi]** untuk memberikan diskon 10% khusus untuk produk dengan kategori "Elektronik".
- **Implementasi Utama (Main Method)**:
  - Baca setiap baris data dan masukkan ke dalam variabel List.
  - Asumsikan bahwa kategori barang hanya ada 3, yaitu {"Elektronik", "Fashion", "Alat Tulis"}.
  - Tampilkan total pendapatan setelah kategori "Elektronik" diberikan diskon 10%.

### Input

Baris pertama adalah banyaknya data transaksi (misalnya n). Sebanyak n baris berikutnya adalah data transaksi dimana setiap baris berisi id, namaProduk (hanya satu kata), jumlah, harga satuan, dan kategori yang masing-masing dipisahkan hanya oleh satu spasi.

### Output

Sebuah bilangan bertipe Double yang menunjukkan nilai total pendapatan dari seluruh transaksi setelah barang elektronik diberi diskon 10%. Nilai dituliskan dengan 2 digit di belakang tanda desimal.

### Contoh Input

```text
5
T01 Laptop 1 10000000 Elektronik
T02 Kemeja 2 150000 Fashion
T03 Mouse 1 200000 Elektronik
T04 Buku 5 50000 AlatTulis
T05 Smartphone 1 5000000 Elektronik
```

### Contoh Output

```text
14230000.00
```

### Keriteria Penilaian

- **Ketepatan OOP**: penggunaan Case Class yang benar untuk menyimpan data transaksi.
- **Paradigma Fungsional**: penggunaan rangkaian HOF sekuensial (seperti filter().map().reduce()) untuk memproses data tanpa menggunakan perulangan while atau for yang bersifat imperatif, kecuali untuk keperluan input data.
- **Struktur Koleksi**: penggunaan kontainer List dan Map yang tepat untuk mengorganisir data.
