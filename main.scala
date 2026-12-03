import scala.io.StdIn._
object main {
    def main(args: Array[String]): Unit = {
        def in_arr: Array[Int] = readLine().split(" ").map(_.toInt).toArray
        println(in_arr.foreach((x) => x * 2))
    }
}
