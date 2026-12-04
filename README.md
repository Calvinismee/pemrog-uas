# KOM120C Pemrograman
- [How to Compile and Run](#how-to-compile-and-run)
- [Take Input](#take-input)
- [Peta Konsep Antar Bab](#peta-konsep-antar-bab)
- [K8: Pemrograman Fungsional](#k8-pemrograman-fungsional)
- [K9: Higher Order Function](#k9-higher-order-function)
- [K10: Higher Order Function Lanjutan](#k10-higher-order-function-lanjutan)
- [K11: Struktur Data dan Container (Array dan List)](#k11-struktur-data-dan-container-array-dan-list)
- [K12: Struktur Data dan Container Lanjutan (Vector, Set, Map)](#k12-struktur-data-dan-container-lanjutan-vector-set-map)
- [Regex di Scala](#regex-di-scala)
- [K13: OOP in Scala](#k13-oop-in-scala)
- [K14: Scala dan Java](#k14-scala-dan-java)

### Docs : https://docs.scala-lang.org/scala3/book/introduction.html
---
## How to Compile and Run
1. `scalac` and `scala`
Compile source code
```bash
scalac main.scala
```

Run the class
```bash
scala main
```

2. `scala-cli`
Langsung compile + run
```bash
scala-cli run main.scala
```

## Take Input

Jangan lupa import librarynya
```scala
import scala.io.StdIn._
```

- Input biasa (ambil satu elemen doang)
```scala
val nama: String = readLine()
val integer: Int = readInt()
val double: Douuble = readDouble()
val boolean: Boolean = readBoolean() 
```

- Input Sekuens Angka
```scala
val nums: List[Int] = readLine().split(" ").map(_.toInt).toList
```
Bisa paka `List` atau `Array` (kalo pake `Array`, pake `.toArray`)

---

## Peta Konsep Antar Bab

| Bab | Topik | Kata kunci |
|---|---|---|
| K8 | Pemrograman Fungsional | first-class object, pure function, `val`/`var`, `def`, `match`, `object` |
| K9 | Higher Order Function | `map`, `filter`, `reduce`, lambda, `_` |
| K10 | HOF Lanjutan | `foreach`, `sorted`/`sortBy`/`sortWith`, `groupBy`, String HOF |
| K11 | Array dan List | struktur data vs container, mutable vs immutable, `head :: tail`, `Nil`, rekursi |
| K12 | Vector, Set, Map | `scala.collection`, himpunan, key-value, `get`/`getOrElse`, `flatMap` |
| K13 | OOP in Scala | class, constructor, case class, companion object, `extends`, abstract class, polymorphism |
| K14 | Scala dan Java | JVM, interoperabilitas, `CollectionConverters`, `asScala` |

---

## K8: Pemrograman Fungsional


**Learning outcome:** memahami paradigma pemrograman fungsional, mengenal Scala, memahami konsep fungsi dalam pemrograman fungsional, dan mengenal struktur pemrograman Scala.

**1. Paradigma fungsional.** 
- **Fungsi** adalah objek utama pemrograman. 
- Memakai fungsi untuk mengolah input data 
- Input data tidak diubah sama sekali

**2. Fungsi sebagai first-class object.** Fungsi diperlakukan seperti nilai biasa:

- Dapat disimpan di sebuah identifier, seperti variabel.
- Dapat dikirim sebagai argumen fungsi lain.
- Dapat dikembalikan oleh fungsi lain.

```scala
val add = (x: Int, y: Int) => x + y

def hitung(x: Int, y: Int, operation: (Int, Int) => Int): Int = operation(x, y)

def createMultiplier(factor: Int): Int => Int = (x: Int) => x * factor
```

Sifat ini membuat alur program *composable*: satu komputasi dibentuk dengan menggabungkan beberapa fungsi.

**3. Fungsi murni (pure function).**

| Ciri fungsi murni | Penjelasan |
|---|---|
| Deterministik | Input yang sama selalu menghasilkan output yang sama |
| Tidak bergantung state luar | Hasil hanya ditentukan oleh argumen |
| Tanpa side effect | Tidak mengubah state di luar fungsi, termasuk memory dan IO |

Contoh fungsi murni dan bukan murni:

```scala
// Murni: output hanya bergantung pada argumen
def hitung(a: Int): Int = 3 * a + 5
println(hitung(4))   // 17

// Bukan murni: bergantung pada var di luar fungsi
var faktor = 3
def hitung2(a: Int): Int = faktor * a + 5
println(hitung2(4))  // 17
faktor = 2
println(hitung2(4))  // 13, input sama tetapi output berbeda
```

**4. Mengenal Scala.**

Strutkur programnya biasanya begini
```scala
// Import library yang dibutuhin
import scala.io.StdIn._

// Bikin object
object main {
    def main(args: Array[String]): Unit = {
        // Algoritma kalian
    }
}
```
- Mirip sama Java
- Nama object harus sama kayak nama file. Contoh, nama file : `main.scala` -> nama object: `main`


**5. Variabel dan tipe data.**

- Tipe data: `Byte`, `Short`, `Int`, `Long`, `Float`, `Double`, `Char`, `String`, `Boolean`, `Unit`, `Null`.
- `var` bersifat mutable (nilai bisa diubah), `val` bersifat immutable (konstan).
- Tipe boleh eksplisit (`var a: String = "Foo"`) atau implisit (`var b = 10`).

**6. Fungsi dalam Scala.**

```scala
def function_name([parameter_list]): [return_type] =
  // function body
```

Nilai kembalian adalah **ekspresi terakhir** dalam fungsi, tanpa keyword `return`.

**7. Input dan output.**

- Output: `println()`.
- Input: `scala.io.StdIn.readInt()`, `readLine()`, `readDouble()`, `readBoolean()`, dan sebagainya.

**8. Struktur kontrol.**

| Struktur | Catatan |
|---|---|
| `if-else` | Merupakan **ekspresi** dan dapat mengembalikan nilai (expression-oriented programming) |
| `match` | Pemilihan banyak kasus, mirip `switch case`; `case _` untuk kasus lainnya |
| `while` | Mirip C/C++ |
| `for (a <- 1 to 4)` | Memakai *generator*, yaitu ekspresi yang menghasilkan nilai secara *lazy* |

Contoh:

```scala
// if-else sebagai ekspresi (mengembalikan nilai)
val x = 70
val hasil = if (x >= 60) "Lulus" else "Tidak Lulus"
println(hasil)                  // Lulus

// match
val angka = 2
val teks = angka match {
  case 0 => "zero"
  case 1 => "one"
  case 2 => "two"
  case _ => "other"
}
println(teks)                   // two

// while
var i = 0
while (i < 3) {
  println(i * i)                // 0, 1, 4
  i += 1
}

// for dengan generator
for (a <- 1 to 4) {
  println("a: " + a)            // a: 1 sampai a: 4
}
```

**9. Object (singleton).** `object` hanya memiliki satu instance, bisa berisi `val`, `def`, dan object lain. Fungsi `main(args: Array[String]): Unit` di dalam object menjadi titik masuk (entry point) aplikasi.

### Ringkasan K8

Pemrograman fungsional membangun program dari komposisi fungsi, dan Scala mendukungnya karena fungsi adalah first-class object. Fungsi sebaiknya murni: bergantung hanya pada argumen dan tidak punya side effect. Scala memakai `val` untuk nilai tetap dan `var` untuk nilai yang bisa berubah, `def` untuk fungsi dengan nilai kembalian berupa ekspresi terakhir, dan struktur kontrol `if`, `match`, `while`, `for` (semuanya mendukung gaya ekspresi). `object` adalah singleton dan tempat fungsi `main`.

---

## K9: Higher Order Function

*K09, Pekan ke-10.*

**Learning outcome:** memahami konsep dan implementasi Higher Order Function (HOF), dan mampu membuat program menggunakan HOF pada List.

### Konsep K9

**1. Definisi HOF.** Fungsi yang (a) menerima fungsi lain sebagai parameter, atau (b) mengembalikan fungsi sebagai hasil. HOF dimungkinkan karena fungsi adalah first-class object.

**2. Fungsi sebagai parameter dan penyederhanaan sintaks.**

```scala
val gaji = Seq(20000, 70000, 40000)
val dobelGaji = (x: Int) => x * 2

gaji.map(dobelGaji)   // fungsi bernama
gaji.map(x => x * 2)  // anonymous function (lambda)
gaji.map(_ * 2)       // idiomatik, memakai placeholder _
```

**3. Fungsi yang mengembalikan fungsi.** `createMultiplier(2)` mengembalikan fungsi `Int => Int`. Contoh lain: `urlBuilder(ssl, domain)` mengembalikan fungsi `(String, String) => String` yang membentuk URL.

**4. Tiga HOF dasar.**

| HOF | Fungsi | Contoh | Hasil |
|---|---|---|---|
| `map` | Memetakan setiap elemen ke nilai baru | `Seq(2,3,4,5).map(_ * 2)` | `List(4, 6, 8, 10)` |
| `filter` | Menyaring elemen berdasarkan kriteria Boolean | `Seq(2,3,4,5).filter(_ % 2 == 0)` | `List(2, 4)` |
| `reduce` | Merangkum/agregasi elemen menjadi satu nilai | `Seq(2,3,4,5).reduce(_ + _)` | `14` |

**5. Manfaat HOF.**

- Kode ringkas, mudah dibaca, fleksibel, dan mengurangi *boilerplate code*.
- Dapat dirangkai berurutan: `data.filter(...).map(...).reduce(...)`. Hasil fungsi pertama menjadi input fungsi kedua, dan seterusnya.

**5b. Contoh pola penyelesaian.** Jumlah kuadrat bilangan 1 sampai 100 yang habis dibagi 2 dan 3 tetapi tidak habis dibagi 5:

```scala
val dt = List.range(1, 100)
val res = dt.filter(x => x % 2 == 0 && x % 3 == 0 && x % 5 != 0)
            .map(x => x * x)
            .reduce(_ + _)
```

Cara berpikirnya: *generate*, lalu *filter*, lalu *map*, lalu *reduce*.

### Ringkasan K9

HOF adalah fungsi yang menerima atau mengembalikan fungsi. Tiga HOF utama untuk koleksi adalah `map` (transformasi), `filter` (seleksi), dan `reduce` (agregasi). Dengan anonymous function dan placeholder `_`, kode menjadi sangat ringkas, dan ketiganya dapat dirangkai menjadi *pipeline* pengolahan data.

---

## K10: Higher Order Function Lanjutan

*K10, Pekan ke-11.*

**Learning outcome:** memahami HOF dan mampu memakainya untuk problem yang lebih kompleks.

### Konsep K10

**1. `foreach` vs `map`.**

- `foreach` menerapkan fungsi ke tiap elemen untuk efek samping (misalnya mencetak), tidak membentuk koleksi baru.
- `map` mengembalikan koleksi baru hasil transformasi.
- Rangkaian yang umum: `dt.map(x => x * x).foreach(x => print(s"$x "))`.

**2. Tiga HOF pengurutan.**

| HOF | Fungsi | Contoh |
|---|---|---|
| `sorted` | Urutan default (angka kecil ke besar) | `List(5,3,1,4,2).sorted` menghasilkan `List(1,2,3,4,5)` |
| `sortBy` | Urut berdasarkan kriteria hasil sebuah fungsi | `buah.sortBy(_.length)` |
| `sortWith` | Urut dengan fungsi pembanding sendiri | `dt.sortWith(_ > _)` menghasilkan urutan menurun |

**3. `groupBy`.** Mengelompokkan elemen berdasarkan kriteria, hasilnya berupa **Map** (`HashMap`: key menjadi value berupa List).

```scala
List(1,3,2,5,2,3,4,1,6).groupBy(_ % 2)
// HashMap(0 -> List(2,2,4,6), 1 -> List(1,3,5,3,1))
```

**4. Operasi dasar pada HashMap (pengantar).**

- `nilaiMutu.view.mapValues(_ + 1).toMap` mengolah value saja.
- `toSeq.sortWith(_._1 < _._1)` mengurutkan Map berdasarkan key.
- `(L1 zip L2).toMap` menggabungkan dua List menjadi Map.

**5. HOF untuk String.** `length`, `split` (tokenisasi), `reverse`, `contains`, `startsWith`/`endsWith`, `toLowerCase`/`toUpperCase`, `indexOf`.

**6. Contoh kasus.**

- *Balik string*: filter yang tidak mengandung substring (`contains`), urutkan menurun menurut panjang (`sortWith`), balik huruf (`reverse`), jadikan huruf besar (`toUpperCase`).
- *Anagram*: `groupBy(_.toLowerCase.sorted)`, lalu ambil `values` yang jumlah anggotanya lebih dari 1, lalu cetak dengan `mkString(", ")`.

**7. Latihan diskusi.** Frekuensi kemunculan bilangan (diurutkan menurut bilangan), dan banyaknya faktor dari tiap bilangan.

### Ringkasan K10

Bab ini memperluas perangkat HOF: `foreach` untuk efek samping, `sorted`/`sortBy`/`sortWith` untuk pengurutan, dan `groupBy` untuk pengelompokan yang menghasilkan Map. Dikombinasikan dengan fungsi String, masalah seperti anagram dapat diselesaikan dalam beberapa baris dengan merangkai HOF.

---

## K11: Struktur Data dan Container (Array dan List)

*K11, Pekan ke-12.*

**Learning outcome:** memahami pengertian struktur data dan container, memahami Array, memahami container List dan Set, dan mampu membuat program dengan Array, List, dan Set.

### Konsep K11

Docs: https://docs.scala-lang.org/scala3/book/collections-classes.html

**1. Struktur data vs container.**

- **Struktur data**: cara mengatur dan menyimpan data secara efisien (Array, Linked List, Stack, Queue, Hash Table, Tree, Graph). Menentukan bagaimana data disimpan, diakses, dan dimanipulasi.
- **Container**: struktur data abstrak yang disediakan pustaka, biasanya dibangun dari struktur data dasar plus fungsi tambahan. Contoh: Lists/Sets/Maps (Java Collection Framework), Vectors/Deques/Unordered Maps (C++ STL), Dictionaries/Sets/Tuples (Python), Lists/Sets/Maps/Tuples (Scala).
- Singkatnya: struktur data adalah pondasi, container adalah implementasi yang membuatnya mudah dipakai.

**2. Manfaat memilih struktur yang tepat.** Efisiensi operasi, pengorganisasian data, keterbacaan dan kemudahan pemeliharaan kode, serta skalabilitas.

**3. Array.** Ukuran tetap, **mutable**, semua elemen bertipe sama, diakses dengan indeks (0-based) memakai tanda kurung: `nums(2)`.

```scala
val nums  = Array(1, 2, 3, 4, 5)
val zeros = Array.fill(5)(0)
nums(3) = 10                       // boleh, Array mutable
nums.map(_ * 2); nums.filter(_ % 2 == 0); nums.sorted; nums.reduce(_ + _)
```

**4. List.** Linear, **immutable**, semua elemen bertipe sama; List kosong ditulis `Nil`. Mengubah elemen (`nums(2) = 10`) menyebabkan error.

**5. Mengolah List (membentuk List baru).**

| Operasi | Hasil untuk `List(1,2,3)` |
|---|---|
| `bil1 ++ bil2` atau `bil1.concat(bil2)` | Gabungan dua List |
| `bil1 :+ 9` | Menambah elemen di belakang: `1 2 3 9` |
| `bil1 :+ bil2` | Menambah List sebagai satu elemen: `1 2 3 List(4, 5)` |

**6. Operator `::` dan rekursi.** List diimplementasikan sebagai *linked list*. `val head :: tail = List(5,3,1,4,2)` memecah menjadi `head = 5` dan `tail = List(3,1,4,2)`. Pola ini dipakai untuk pengolahan rekursif dengan `match`:

```scala
def jumlah(L: List[Int]): Int = L match {
  case Nil        => 0
  case head::tail => head + jumlah(tail)
}
```

**7. HOF vs rekursi.** Banyak masalah (menghitung kemunculan nilai dengan `count`, menjumlah elemen genap dengan `filter` lalu `reduce`) dapat diselesaikan dengan HOF atau rekursi. Rekursi diperlukan saat masalah tidak dapat diselesaikan dengan HOF.

**8. Latihan diskusi.** Merge dua list terurut, menghapus elemen yang sama dan bersebelahan (menyisakan satu), dan menghapus semua elemen yang sama dan bersebelahan.

### Ringkasan K11

Struktur data adalah fondasi, container adalah implementasi siap pakai di pustaka. `Array` bersifat tetap ukurannya dan mutable, sedangkan `List` immutable dan berupa linked list sehingga cocok diproses rekursif dengan pola `head :: tail` dan `Nil`. Setiap permasalahan pada List dapat didekati dengan HOF (ringkas) atau fungsi rekursif (lebih umum).

---

## K12: Struktur Data dan Container Lanjutan (Vector, Set, Map)

*K12, Pekan ke-13.*

**Learning outcome:** memahami Vector, Set, dan Map, memahami persamaan dan perbedaan Array, List, Vector, Set, dan Map, serta mampu membuat program dengan Vector, Set, dan Map.

### Konsep K12

**1. Scala Collections: mutable vs immutable.**

- Koleksi **mutable** dapat diubah langsung. Koleksi **immutable** tidak berubah; operasi tambah/hapus/perbarui menghasilkan koleksi baru.
- Package: `scala.collection`, `scala.collection.mutable`, `scala.collection.immutable`.
- Secara default Scala memilih **immutable**. Untuk versi mutable: `import scala.collection.mutable`.

**2. Vector.** Koleksi immutable dengan akses acak ke elemen, bertipe sama, lebih efisien untuk koleksi besar.

- Menambah elemen: `nums :+ 9` (belakang), `0 +: nums` (depan), `nums ++ num2` (gabung).
- `head`, `tail`, `sum`, `max`, `min`, `reverse`, `sorted`.
- Contoh rekursif: merge sort dua Vector terurut dengan `V1.head +: merge(V1.tail, V2)`.

**3. Set.** Representasi himpunan: **tidak ada elemen duplikat** dan urutan tidak penting. Default immutable.

| Operasi | Immutable Set | Mutable Set |
|---|---|---|
| Tambah | `s + 6` (Set baru) | `s += 6` (mengubah Set) |
| Hapus | `s - 5` (Set baru) | `s -= 5` (mengubah Set) |

Prinsip umum: operasi pada immutable collection menghasilkan collection baru, pada mutable collection mengubah collection itu sendiri.

Operasi himpunan: `union` atau `|`, `intersect` atau `&`, `diff`, `contains`.

**4. Mengubah List menjadi Set.** `toSet`, `Set(myList: _*)`, atau `foldLeft(Set.empty[Int])(_ + _)`.

**5. `flatMap`.** Seperti `map` tetapi sekaligus meratakan (*flatten*) hasilnya. Contoh: `listLang.flatMap(_.split(" "))` mengubah kumpulan kalimat menjadi List kata.

**6. Map.** Menyimpan pasangan **key-value** (misal NIM dan nama, huruf mutu dan nilai mutu). Terdapat versi mutable dan immutable, default immutable.

- Tambah/kurang: `nilaiMutu + ("AB" -> 3.5)`, `nilaiMutu - "F"`; pada mutable Map memakai `+=` dan `-=`.
- Akses: **tidak aman** `m("C")` (runtime error bila key tidak ada) vs **aman** `m.get("C")` yang menghasilkan `Some(2)` atau `None`; `getOrElse("E", -1)` memberi nilai alternatif.
- HOF pada Map: `map { case (key, value) => ... }` dan `filter { case (key, value) => ... }`.

**7. Perbandingan koleksi.**

| Koleksi | Mutable? | Duplikat | Ciri utama |
|---|---|---|---|
| `Array` | Mutable (ukuran tetap) | Boleh | Akses indeks, 0-based |
| `List` | Immutable | Boleh | Linked list, cocok untuk `head :: tail` dan rekursi |
| `Vector` | Immutable | Boleh | Akses acak, efisien untuk koleksi besar |
| `Set` | Default immutable, ada `mutable.Set` | Tidak boleh | Konsep himpunan, urutan tidak penting |
| `Map` | Default immutable, ada `mutable.Map` | Key unik | Pasangan key-value |

**8. Latihan diskusi.** `uniqueWords()` (Set dari semua kata, gunakan regex untuk membuang tanda baca), dan `wordFreq()` (Map frekuensi kata huruf kecil).

### Ringkasan K12

Scala membedakan koleksi mutable dan immutable, dengan immutable sebagai default. `Vector` adalah alternatif List untuk akses acak. `Set` menjamin elemen unik dan menyediakan operasi himpunan, dan `Map` menyimpan pasangan key-value dengan akses aman memakai `get`/`getOrElse`. `flatMap` meratakan hasil `map`. Memilih koleksi yang tepat membuat program lebih efisien dan bersih.

---

---

## Regex di Scala

**Learning outcome:** memahami regular expression (regex) dan mampu memakainya untuk mencari, memvalidasi, mengganti, dan memecah String.

### Konsep Regex

**1. Definisi.** Regex adalah pola (pattern) untuk mencocokkan teks. Di Scala, String diubah menjadi objek `Regex` dengan method `.r`, dan raw string `"""..."""` dipakai supaya `\` tidak perlu ditulis dua kali.

```scala
val pola = "[0-9]+".r
val pola2 = """\d+""".r   // raw string: cukup satu backslash
```

**2. Metacharacter dasar.**

| Pola | Arti | Contoh cocok |
|---|---|---|
| `.` | Satu karakter apa saja (kecuali newline) | `a.c` cocok `abc` |
| `\d` / `\D` | Digit / bukan digit | `\d\d` cocok `42` |
| `\w` / `\W` | Huruf, angka, `_` / kebalikannya | `\w+` cocok `halo_1` |
| `\s` / `\S` | Whitespace / bukan whitespace | `\s+` cocok spasi, tab |
| `[abc]` | Salah satu dari a, b, c | `[aiu]` |
| `[a-z]` | Rentang karakter | `[A-Za-z]` |
| `[^abc]` | Selain a, b, c | `[^0-9]` |
| `^` / `$` | Awal / akhir String | `^\d+$` |
| `\b` | Batas kata (word boundary) | `\bkata\b` |
| `\\.` | Karakter spesial yang di-escape | `\.` cocok titik asli |

**3. Quantifier (jumlah kemunculan).**

| Pola | Arti |
|---|---|
| `*` | 0 kali atau lebih |
| `+` | 1 kali atau lebih |
| `?` | 0 atau 1 kali (opsional) |
| `{n}` | Tepat n kali |
| `{n,}` | Minimal n kali |
| `{n,m}` | Antara n sampai m kali |

Secara default quantifier bersifat *greedy* (mengambil sepanjang mungkin). Tambahkan `?` (misal `.*?`) untuk *lazy* (sependek mungkin).

**4. Group dan alternation.**

- `( ... )` : *capture group*, bagian yang cocok bisa diambil.
- `(?: ... )` : non-capturing group.
- `a|b` : alternation (a atau b), misal `(jpg|png)`.

**5. Method String dan Regex yang sering dipakai.**

| Method | Fungsi | Contoh | Hasil |
|---|---|---|---|
| `s.matches(regex)` | Apakah **seluruh** String cocok | `"2024".matches("\\d+")` | `true` |
| `r.findFirstIn(s)` | Kecocokan pertama, hasilnya `Option` | `"\\d+".r.findFirstIn("a12b34")` | `Some(12)` |
| `r.findAllIn(s)` | Semua kecocokan (iterator) | `"\\d+".r.findAllIn("a12b34").toList` | `List(12, 34)` |
| `s.replaceAll(regex, x)` | Ganti semua yang cocok | `"a1b2".replaceAll("\\d", "#")` | `a#b#` |
| `s.replaceFirst(regex, x)` | Ganti kecocokan pertama saja | `"a1b2".replaceFirst("\\d", "#")` | `a#b2` |
| `s.split(regex)` | Pecah String berdasarkan pola | `"a, b;c".split("[,;]\\s*")` | `Array(a, b, c)` |

Perhatikan: `matches` menuntut **seluruh** String cocok, sedangkan `findFirstIn` / `findAllIn` mencari di **bagian mana pun**.

**6. Pattern matching dengan regex.** Capture group bisa diekstrak lewat `match`. Objek `Regex` dipakai sebagai extractor, dan jumlah variabel harus sama dengan jumlah group.

```scala
val tanggal = """(\d{4})-(\d{2})-(\d{2})""".r

"2026-12-04" match {
  case tanggal(th, bln, tgl) => println(s"Tahun $th, bulan $bln, tanggal $tgl")
  case _                     => println("Format salah")
}
```

**7. Contoh pola penyelesaian.**

```scala
// Validasi: hanya angka
"12345".matches("\\d+")                         // true

// Ambil semua angka dari teks
"\\d+".r.findAllIn("Harga 15000 dan 2500").toList.map(_.toInt)
// List(15000, 2500)

// Buang tanda baca, huruf kecil, lalu pecah jadi kata (latihan uniqueWords K12)
val teks = "Halo, dunia! Halo Scala."
val kata = teks.replaceAll("[^A-Za-z\\s]", "").toLowerCase.split("\\s+")
// Array(halo, dunia, halo, scala)

// wordFreq() dengan groupBy (gabungan regex + HOF)
kata.groupBy(identity).map { case (k, v) => (k, v.length) }
// Map(halo -> 2, dunia -> 1, scala -> 1)

// Validasi email sederhana
"abc@ipb.ac.id".matches("""[\w.]+@[\w.]+\.[a-z]{2,}""")   // true
```

### Ringkasan Regex

Regex adalah pola untuk mencari dan memanipulasi teks. Di Scala, pola dibuat dengan `.r` (pakai raw string `"""..."""` supaya backslash tidak berlipat). Metacharacter (`\d`, `\w`, `\s`, `[]`, `^`, `$`) menentukan karakter apa yang cocok, quantifier (`*`, `+`, `?`, `{n,m}`) menentukan berapa kali, dan group `( )` memungkinkan pengambilan bagian teks lewat pattern matching. Method utama: `matches` (cocok seluruhnya), `findFirstIn` / `findAllIn` (cari), `replaceAll` (ganti), dan `split` (pecah). Regex sering digabung dengan HOF seperti `map`, `filter`, dan `groupBy`.

---

## K13: OOP in Scala

*K13, Pekan ke-14.*

**Learning outcome:** memahami object dalam Scala, memahami paradigma hybrid, dan mampu membuat object dan class serta beberapa konsep OOP dalam Scala.

### Konsep K13

**1. Scala sebagai multi-paradigm.** Mendukung class dan object, constructor dan instantiasi, encapsulation, inheritance, dan polymorphism. Fitur OOP dapat dikombinasikan dengan konsep fungsional (paradigma *hybrid*).

**2. Class dan object.**

- **Class** adalah blueprint objek, berisi atribut dan method. Instansiasi dengan `new`.
- **Object** adalah *singleton instance*, dipakai untuk anggota *static* (atribut dan method yang terhubung ke class), misalnya object `Aritmatika` berisi `tambah`, `kurang`, `kali`, `bagi`, `modulo`.

**3. Constructor.**

- **Primary constructor**: parameter ditulis langsung setelah nama class, `class Orang(nama: String, usia: Int)`.
- **Auxiliary constructor**: memakai `def this`, umumnya untuk nilai default, `def this(nama: String) = this(nama, 0)`.

**4. Case class.** Class untuk pemodelan data yang tidak dapat diubah. Bisa dibuat tanpa `new`, punya `copy` (misal `p1.copy(usia = 26)`), dan banyak dipakai pada *pattern matching*.

```scala
case class Orang(nama: String, usia: Int)
p2 match { case Orang(nama, usia) => println(s"Nama: $nama | Usia: $usia") }
```

**5. Companion object.** Object dengan nama yang sama dengan class dan berada dalam satu file. Class dan companion object dapat saling mengakses anggota `private`.

**6. Inheritance.** Memakai keyword `extends`, dan `override` untuk menimpa method.

```scala
class Mhs(nama: String, usia: Int, ipk: Double) extends Orang(nama, usia)
```

**7. Abstract class.** Mendefinisikan atribut/metode abstract, hanya bisa diturunkan dan tidak bisa diinstansiasi (`abstract class Ruang2D { def luas: Double }`).

**8. Polymorphism.** Objek dari berbagai subclass diperlakukan sebagai tipe induknya.

```scala
val daftar = List[Ruang2D](new Segiempat(3, 5), new Lingkaran(5))
daftar.map(x => x.luas).reduce(_ + _)   // 15.0 + 78.5 = 93.5
```

Contoh ini sekaligus memperlihatkan kombinasi OOP (class, polymorphism) dan fungsional (`map`, `reduce`).

**9. Latihan diskusi.** Class `BankAccount` dengan `accNumber` dan `balance`, method menabung/mengambil uang, serta fungsi `accBalance` yang mengolah `Map` daftar transaksi per akun.

### Ringkasan K13

Scala mendukung OOP lengkap: class, object (singleton), constructor primary dan auxiliary, case class, companion object, inheritance (`extends`/`override`), abstract class, dan polymorphism. Karena sifatnya hybrid, fitur OOP dapat digabung dengan HOF dan koleksi untuk menghasilkan program yang fleksibel.

---

## K14: Scala dan Java

*K14, Pekan ke-15.*

**Learning outcome:** memahami interoperabilitas Java dan Scala, memahami mekanisme interaksi keduanya, dan mampu mengelola Java Collection dalam pemrograman Scala.

### Konsep K14

**1. Interoperability.** Kemampuan sistem/aplikasi yang berbeda untuk berkomunikasi dan bertukar data. Pada Scala dan Java, kode salah satu bahasa dapat dipakai dari bahasa lain dengan beberapa penyesuaian. Hal ini dimungkinkan karena keduanya berjalan di **JVM (Java Virtual Machine)**.

**2. Keunggulan Scala.** Fitur fungsional ("write less, work more"), struktur data bawaan, dukungan OOP.

**3. Tiga skema interaksi.**

1. Menggunakan **Java library** dalam Scala.
2. Mengonversi **Java Collections** ke **Scala Collections**, atau sebaliknya.
3. Menggunakan **Java class** buatan sendiri yang di-import ke program Scala.

**4. Memakai Java library di Scala.** `import` kelas Java, buat objek dengan `new`, panggil method seperti di Java.

```scala
import java.util.{ArrayList, Collections}
val list = new ArrayList[String]()
list.add("B. Scala"); list.add("A. Java")
Collections.sort(list)
list.forEach(println)
```

**5. Konversi koleksi.** Impor `scala.jdk.CollectionConverters._`, lalu:

- `javaList.asScala` menghasilkan `Buffer` Scala.
- `javaMap.asScala` menghasilkan `Map` Scala.

**6. Memakai Java class di Scala.** Class Java (contoh `Person` dengan `getName`/`setName`) dapat langsung di-import dan dipakai, dan method-nya dipanggil seperti biasa.

**7. Latihan diskusi.** Program Scala yang memakai Java `HashMap` langsung untuk daftar nama dan usia, dituliskan dengan iterator.

### Ringkasan K14

Karena Scala dan Java sama-sama berjalan di JVM, library dan class Java dapat dipakai langsung dalam Scala memakai `import` dan `new`. Java Collection dapat diubah ke Scala Collection (dan sebaliknya) dengan `CollectionConverters` dan `asScala`, sehingga fitur fungsional Scala tetap dapat dipakai pada data dari Java.

---