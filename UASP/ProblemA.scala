import scala.io.StdIn._

object ProblemA {
    def hitung(nums: List[Int], A: Int, B: Int): Int = {
        nums.filter((x) => x % A == 0 || x % B == 0)
        .map(_ * 2).reduce(_ + _)
    }
    def main(args: Array[String]): Unit = {
        val NAB: List[Int] = readLine().split(" ").map(_.toInt).toList
        val N: Int = NAB(0)
        val A: Int = NAB(1)
        val B: Int = NAB(2)
        val nums: List[Int] = readLine().split(" ").map(_.toInt).toList
        println(hitung(nums, A, B))
    }
}