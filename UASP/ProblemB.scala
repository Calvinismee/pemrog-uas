import scala.io.StdIn._

object ProblemB {
    def trimWords(L: List[String]): List[String] = {
        L.flatMap(_.toLowerCase.split("[^a-z]+"))
        .filter(_.length > 4)
    }

    def filterWords(L: List[String]): List[String] = {
        trimWords(L).groupBy(identity).// => Map[String, List[String]]
        map((k, v) => (k, v.length)).filter(_._2 >= 3)
        .toList.sortWith {(x, y) =>
            if(x._2 == y._2) {
                x._1 < x._1
            } else {
                x._2 > x._2
            }
        }.map(_._1).take(5)
    }

    def main(args: Array[String]): Unit = {
        val n: Int = readInt()
        var kalimat: List[String] = List()
        for(i <- 1 to n) {
            val line: String = readLine()
            kalimat = kalimat :+ line
        }
        println(filterWords(kalimat).mkString("\n"))
    }
}