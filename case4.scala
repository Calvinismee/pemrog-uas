import scala.io.StdIn._

object case4 {
    def merge(L1: List[Int], L2: List[Int]) : List[Int] = {
        (L1, L2) match {
            case (Nil, Nil) => Nil
            case (_, Nil) => L1
            case (Nil, _) => L2
            case (h1::t1, h2::t2) => {
                if (h1 < h2) h1::merge(t1, h2::t2)
                else h2::merge(t2, h1::t1)

            }
        }
        
    }
    def main(args: Array[String]): Unit = {
        val L1 : List[Int] =readLine().split(" ").map(_.toInt).toList
        val L2 : List[Int] =readLine().split(" ").map(_.toInt).toList
        println(merge(L1, L2).mkString(" "))
    }
}