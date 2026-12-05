import scala.io.StdIn._

object case2 {
    
    def sumSquared(A: Array[Int]) : Int = {
        A.filter((x) => x % 2 == 0).map((x) => x * x).reduce(_ + _)
    }

    def main(args: Array[String]) : Unit = {
        def nums: Array[Int] = readLine().split(" ").map(_.toInt).toArray
        println(sumSquared((nums)))
    }
}