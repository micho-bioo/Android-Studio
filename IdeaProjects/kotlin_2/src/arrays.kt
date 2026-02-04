fun main(args: Array<String>) {
//    arrays hold multiple variables
    val myArray= arrayOf(1,20,37,41,56,78)
    val myArray2= arrayOf("Kenya","Rwanda","Burundi","Uganda","Tanzania")

myArray2[2]="USA"

    println(myArray[0])
    println("I was born in ${myArray2[3]}")
//    arrays have indexes starting from 0
    for (i in myArray2)
        println(i)

}
