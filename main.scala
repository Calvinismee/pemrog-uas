import scala.io.StdIn._

object main {
  def merge(L1: List[Int], L2: List[Int]): List[Int] = {
    (L1, L2) match {    
        case (Nil, Nil) => Nil
        case (_, Nil) => L1
        case (Nil, _) => L2
        case (h1::t1, h2::t2) => {
            if (h1 < h2) {
                h1 +: merge(t1, h2::t2)
            }
            // h2 >= h1
            else  h2 +: merge(h1::t1, t2)
        }
    }
    
  }

  def main(agrs: Array[String]): Unit = {
    val L1: List[Int] = List(1, 4, 7)
    val L2: List[Int] = List(3, 9, 10, 15)
    println(merge(L1, L2))
  }
}
