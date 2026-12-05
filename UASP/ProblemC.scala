import scala.io.StdIn._
import Penjualan.hitungTotal

case class Transaksi(
    id: String,
    namaProduk: String,
    jumlah: Int,
    hargaSatuan: Double,
    kategori: String
) 

object Penjualan {
    def filterKategori(daftar: List[Transaksi], kat: String): List[Transaksi] = {
        daftar.filter((x) => x.kategori == kat)
    }

    def beriDiskonElektronik(daftar: List[Transaksi]): List[Transaksi] = {
        val daftarElektronik: List[Transaksi] = filterKategori(daftar, "Elektronik")
        val daftarLain: List[Transaksi] = daftar.filter((x) => x.kategori != "Elektronik")
        daftarElektronik.map {
            case Transaksi(id, namaProduk, jumlah, hargaSatuan, kategori) => 
                Transaksi(id, namaProduk, jumlah, 0.9 * hargaSatuan, kategori) // 0.9 * hargaSatuan
        }.concat(daftarLain)
    }

    def hitungTotal(daftar: List[Transaksi]): Double = {
        beriDiskonElektronik(daftar)
        .map((x) => x.hargaSatuan * x.jumlah)
        .reduce(_ + _)
    }
}

object ProblemC {
  def main(args: Array[String]): Unit = {
    val n: Int = readInt()
    var listInput: List[Transaksi] = List()
    for (i <- 1 to n) {
        val line: List[String] = readLine().split(" ").toList
        val id: String = line(0)
        val namaProduk: String = line(1)
        val jumlah: Int = line(2).toInt
        val hargaSatuan: Double = line(3).toDouble
        val kategori: String = line(4)
        val tr: Transaksi = Transaksi(id, namaProduk, jumlah, hargaSatuan, kategori)
        listInput = listInput :+ tr
    }
    printf("%.2f\n", hitungTotal(listInput))
  }
}
