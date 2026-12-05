## A. Mengolah Data

| Limit | Value |
| :---- | :---- |
| Time limit | 2 s |
| Memory limit | 256 MB |

### Deskripsi

Seorang mahasiswa IPB ingin mengolah N buah data bilangan bulat dengan prosedur sebagai berikut:

1. Ambil setiap data yang habis dibagi A atau B
2. Kalikan data yang memenuhi syarat (1) dengan nilai 2
3. Jumlahkan data hasil dari proses (2)

### Persyaratan

- **Transformasi Dat**a: Data berupa beberapa beberapa bilangan bulat dimasukkan ke dalam sebuah List[Int].
- **Penyaringan Data (filtering)**: Saring setiap data yang habis dibagi A atau B.

### Kriteria Penilaian

1. Ketepatan HOF.
2. Kerapihan Kode.

### Input

Input data diberikan dengan format:

```text
N A B
A1 A2 … AN
```

### Output

Sebuah bilangan bulat sesuai deskripsi soal.

### Contoh Input

```text
7 3 4
1 24 15 6 10 7 8
```

### Contoh Output

```text
106
```
