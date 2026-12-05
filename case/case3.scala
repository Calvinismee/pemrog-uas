import scala.io.StdIn._
import java.util.HashMap

object case3 {
    
    def groupNum(A: Array[Int]) : Seq[(Int, Array[Int])] = {
        A.groupBy(identity).toSeq.sortBy(_._1)
    }

    def main(args: Array[String]) : Unit = {
        val nums: Array[Int] = readLine().split(",").map(_.toInt).toArray
        val result : Seq[(Int, Array[Int])] = groupNum((nums))
        result.foreach {
            (k,v) => println(s"${k} -> ${v.length}")
        }

    }
}