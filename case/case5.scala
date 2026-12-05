import scala.io.StdIn._
import scala.collection.immutable.HashMap

object case5 {
  def flattenInput(L: List[String]) : List[String] = {
    L.flatMap(_.toLowerCase.split("[^a-z]+")).filter(_.nonEmpty)
  }

  def wordCount(L: List[String]): Map[String, Int] = {
    flattenInput(L).groupBy(identity).map((k ,v) => (k, v.length))
  }

  def main(args: Array[String]): Unit = {
    val kalimat = List(
      "Hello, world!",
      "Hello Scala.",
      "Functional Programming in Scala",
      "Scala is fun."
    )


    println(wordCount(kalimat))
  }
}
