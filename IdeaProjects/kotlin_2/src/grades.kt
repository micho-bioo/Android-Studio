fun main(args: Array<String>) {
    print("Enter marks:")
    val grade=Integer.valueOf(readlnOrNull())
    if (grade>100){
        println("INVALID INPUT")
    }
    else if(grade>=80){
        println("Distinction")
    }
    else if(grade>=60){
        println("Credit")
    }
    else if(grade>=50){
        println("pass")
    }
    else{
        println("fail")
    }




}