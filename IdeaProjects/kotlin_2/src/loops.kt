//for loops are used in arrays
fun main(args: Array<String>) {
//    while loop
    var num=10
    while (num>=5){
        println(num)
        num++
//        the num-- decreases the num which is 10 by 1
//        the num-=2 decreases the num which is 10 by 2
    }
    val students= arrayOf("James","Daniel","Mark","Ann","Abigael")
    students.sort()
//    .sort is an inbuilt function
    for(i in students){
        println(i)
    }
    val numbers= arrayOf(23,67,98,-23,75,23,39,45,-8,89)
    numbers.sort()
    for(n in numbers){
        println(n)
    }
}