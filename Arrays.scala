import scala.collection.mutable.ArrayBuffer

// Arrays, ArrayBuffers, for-comprehensions and multi-dimensional arrays.
object Arrays:
  def main(args: Array[String]): Unit =
    val favNums = new Array[Int](20)

    val friends = Array("Bob", "Nil")
    friends(0) = "Sue"
    println("Best friends " + friends(0))

    val friends2 = ArrayBuffer[String]()
    friends2.insert(0, "Phil")
    friends2 += "Mark"
    friends2 ++= Array("Susy", "Paul")
    friends2.insertAll(1, Seq("M", "N", "O", "P"))
    friends2.remove(1, 2)

    for friend <- friends2 do println(friend)

    for j <- favNums.indices do
      favNums(j) = j
      println(favNums(j))

    val favNumsTimes2 = for num <- favNums yield 2 * num
    favNumsTimes2.foreach(println)

    val favNumsDiv4 = for num <- favNums if num % 4 == 0 yield num
    favNumsDiv4.foreach(println)

    val multTable = Array.ofDim[Int](10, 10)
    for i <- 0 to 9; j <- 0 to 9 do multTable(i)(j) = i * j
    for i <- 0 to 9; j <- 0 to 9 do printf("%d : %d = %d\n", i, j, multTable(i)(j))

    println("Sum: " + favNums.sum)
    println("Min: " + favNums.min)
    println("Max: " + favNums.max)

    val descending = favNums.sortWith(_ > _)
    val ascending = favNums.sortWith(_ < _)
    println(descending.mkString(", "))
    println(ascending.mkString(", "))
