// Tuples: field access, iteration and toString.
object Tuples:
  def main(args: Array[String]): Unit =
    val tupleMarge = (103, "Marge Simpson", 10.25)

    printf("%s owes us $%.2f\n", tupleMarge._2, tupleMarge._3)

    // print every value in the tuple
    tupleMarge.productIterator.foreach(println)

    println(tupleMarge.toString)
