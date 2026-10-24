import scala.collection.mutable

// Immutable and mutable maps.
object Maps:
  def main(args: Array[String]): Unit =
    val employees = Map("Manager" -> "Bob Smith", "Secretary" -> "Sue Brown")
    if employees.contains("Manager") then
      printf("Manager: %s\n", employees("Manager"))

    val customers = mutable.Map(100 -> "Paul Smith", 101 -> "Sally Smith")
    printf("Cust 1: %s\n", customers(100))

    customers(100) = "Tom Marks"
    customers(102) = "Megan Swift"

    for (k, v) <- customers.toSeq.sortBy(_._1) do printf("%d : %s\n", k, v)
