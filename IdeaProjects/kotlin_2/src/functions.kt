fun myfunction(){
    println("This is my first function")
}
//the code can't run without the fun main function and it can appear either above or below
fun main(args: Array<String>) {
    myfunction()
    add()
}
fun add(){
    print("Enter first number:")
    val fnum=Integer.valueOf(readlnOrNull())
    print("Enter second number:")
    val snum=Integer.valueOf(readlnOrNull())

    println("the sum of $fnum and $snum is ${fnum+snum}")

}
//arguments are treated as variables
//the arguments are matched with their correct data types
fun studreg(fname:String,lname:String,age:Int){
    println("Student name is $fname $lname and I'm $age years old  ")
}