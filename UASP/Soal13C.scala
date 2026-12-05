import scala.io.StdIn._
import java.util.ArrayList
import scala.jdk.CollectionConverters._
import Hitung.hitungPendapatan


case class TransaksiToko(
    idProduk: Int,
    jumlahBarang: Int,
    hargaSatuan: Int
)

object Hitung {
    def hitungPendapatan(transaksi: List[TransaksiToko], minJumlah: Int, batasPendapatan: Int): Unit = {
        val a = transaksi.
        filter(_.jumlahBarang >= minJumlah)
        .groupBy(_.idProduk).map { // Map[101, List[Transaksi(101)...]
            (k, v) => {
                (k, v.map((x) => x.jumlahBarang * x.hargaSatuan).reduce(_+_))
            }
        }.filter(_._2 >= batasPendapatan) // Map[Int, Int (Pendapatan)]
        
        println(a.size)
        a.foreach((k,v) => {
            println(s"${k} ${v}")
        })
        
    }
}

object Soal13C {
  def main(args: Array[String]): Unit = {
    val barisPertama: List[Int] = readLine().split(" ").map(_.toInt).toList
    val n: Int = barisPertama(0)
    val minJumlah: Int = barisPertama(1)
    val batasPendapatan: Int = barisPertama(2)
    var list:  List[TransaksiToko] = List()
    for (i <- 1 to n) {
        val line: List[Int] = readLine().split(" ").map(_.toInt).toList
        val id: Int = line(0)
        val jumlahBarang: Int = line(1)
        val hargaSatuan: Int = line(2)
        var trToko: TransaksiToko = TransaksiToko(id, jumlahBarang, hargaSatuan)
        list = list :+ trToko
    }
    hitungPendapatan(list, minJumlah, batasPendapatan)   
  }
}
