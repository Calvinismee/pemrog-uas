1. Buat fungsi untuk menghitung banyaknya nama yang memiliki huruf tertentu dari deret sejumlah nama orang.

Contoh :
```text
John Adam Smith Aaron
h
```
Output:
```Text
2
```
---

2. Buat fungsi yang menerima input berupa deret sembarang bilangan bulat, dan menghitung jumlah kuadrat dari setiap elemen bilangan yang genap.

Contoh

Input
```text
2 3 6 8 9 11
```

Output: 
```text
104
```

Penjelasan: 
$2^2 + 6^2 + 8^2 = 4 + 36 + 64 = 104$

---

3. Buat program Scala yang menerima input berupa deret sembarang bilangan
bulat, dan menghitung frekuensi kemunculan setiap bilangan. Output diurutkan
menurut bilangannya.

Contoh Input:

```text
1,5,8,2,5,5,1,2,3
```

Contoh Output:
```text
1 -> 2
2 -> 2
3 -> 1
5 -> 3
8 -> 1
```

4. Buatlah program untuk melakukan proses merge sort dari 2 list yang elemennya
sudah terurut, menghasilkan sebuah list baru yang terurut.
Contoh Input:

```text
1 4 7
3 9 10 15
```

Contoh Output:

```text
1 3 4 7 9 10 15
```

---

5. Buatlah sebuah fungsi yang menerima kumpulan string yang merepresentasikan kalimat-kalimat, kemudian menghasilkan himpunan Map yang menunjukkan frekuensi kemunculan dari semua kata (dalam huruf kecil) yang ada pada kumpulan kalimat tersebut.

Contoh:

```scala
val kalimat = List(
    "Hello, world!",
    "Hello Scala.",
    "Functional Programming in Scala",
    "Scala is fun."
)

println(wordFreq(kalimat))
```

```text
HashMap(in -> 1, is -> 1, world -> 1, programming -> 1, scala -> 3, fun -> 1, hello -> 2, functional -> 1)
```
---