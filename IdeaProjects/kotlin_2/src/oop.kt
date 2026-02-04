class Myclass{
//    data member
//    private ad protected
    var name="My name is Derrick"

//    member function
    fun display(){
         println(name)
    }

}

fun main(args: Array<String>) {
    val obj = Myclass()
    obj.display()

//creating object for carclass
    val myobj2 = Car()
    myobj2.model="Toyota"
    myobj2.make="Corolla"
    myobj2.yearofman=2020
    println("my fav car is $")

    val myobj3 = Sports()
    myobj3.type="hockey"
    myobj3.players=11

println("I love ${myobj3.type} with ${myobj3.players}")

}
class Car {
    var model = ""
    var make = ""
    var yearofman = 0
}
class Sports{
    var type=""
    var players =0
}