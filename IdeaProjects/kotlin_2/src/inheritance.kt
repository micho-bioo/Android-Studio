//open makes a class to be the parent class or the super class
open class Parentclass{
    val father="he likes watching football"
    val mother="she likes shopping"

}
//the classes that inherit traits from the parent or thr super class are called the child class

class Boychildclass:Parentclass(){
    fun boy(){
        println(father)
    }


}


class Girlchildclass:Parentclass(){
    fun girl(){
        println(mother)
    }


}

fun main(args: Array<String>) {
    val obj=Boychildclass()
    obj.boy()
    val obj2=Girlchildclass()
    obj2.girl()

}