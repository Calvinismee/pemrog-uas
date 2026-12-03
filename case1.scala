import scala.io.StdIn._

object case1 {
    def nameFilter(L: List[String], c: Char) : Int= {
        L.filter((x) => x.toLowerCase().contains(c)).length
    }
    def main(args: Array[String]) : Unit = {
        val names : List[String] = readLine().split(" ").toList
        val c : Char = readChar()
        println(nameFilter(names,c))
    }
}