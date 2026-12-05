## B. Trend Topik Media Sosial

| Limit | Value |
| :---- | :---- |
| Time limit | 2 s |
| Memory limit | 256 MB |

### Deskripsi

Seorang analis media sosial ingin mengekstrak kata kunci penting dari sekumpulan komentar pengguna. Anda diminta untuk membuat program yang dapat membersihkan kalimat, menyaring kata-kata berdasarkan kriteria tertentu, dan menyajikannya secara terurut.

### Persyaratan

- **Transformasi Data**: data berupa beberapa kalimat dimasukkan ke dalam sebuah List[String]. Gunakan HOF yang tersedia untuk memecah seluruh kalimat tersebut menjadi daftar kata-kata tunggal.
- **Pembersihan Kata**:
  - Ubah semua kata menjadi huruf kecil (*lowercase*).
  - Hapus karakter non-alfabet (seperti tanda koma atau titik) jika ada.
- **Penyaringan Data (filtering)**: Saring kata-kata tersebut sehingga hanya menyisakan kata yang memiliki panjang lebih dari 4 karakter untuk menghindari kata depan atau kata sambung yang umum.
- **Keunikan Data**: Pastikan tidak ada kata kunci yang duplikat dalam hasil akhir, dan juga pastikan mencatat banyaknya kemunculan kata kunci. Kata-kata kunci yang diambil hanyalah yang memiliki kemunculan lebih dari/sama dengan 3.
- **Pengurutan dan Output**:
  - Urutkan kata kunci tersebut berdasarkan jumlah kemunculannya secara menurun (*descending*).
  - Tampilkan paling banyak 5 kata kunci teratas.

### Input

Baris pertama adalah sebuah bilangan bulat yang menunjukkan banyaknya kalimat. Baris-baris berikutnya adalah kalimat-kalimat pesan di media sosial.

### Output

Paling banyak 5 kata kunci yang unik yang terurut berdasarkan jumlah kemunculannya secara menurun (*descending*).

### Contoh Input

```text
3
Scala is very powerful programming for big data processing. Scala is a programming language that uses the functional paradigm.
Functional programming in Scala is fun and clean.
Learning Scala makes you a better developer, expecially functional programming.
```

### Contoh Output

```text
programming
scala
functional
```

Kriteria Penilaian

- **Ketepatan HOF**: terutama untuk tokenisasi kalimat menjadi kata.
- **Manipulasi String**: penggunaan metode untuk pengolahan dan pembersihan karakter secara efektif.
- **Logika Koleksi**: kemampuan mengubah list menjadi kumpulan data unik (Map).
- **Kerapian Kode**: menggunakan pemanggilan fungsi secara sekuensial (contoh: data.flatMap().map().filter().sorted) agar kode lebih ringkas dan mudah dibaca..

###
