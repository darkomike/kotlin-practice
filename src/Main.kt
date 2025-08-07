fun main() {

    //For loops
    for (i in 1..10){
        println("I is $i")
    }

    for (i in 10 until 20){
        println("I is $i")
    }
    for (i in 30 downTo 20){
        println("I is $i")
    }

    for (i in 30 until 50 step 2){
        println("I is $i")
    }

    //While Loops
    var number = 0
    outer@ while (number<10){
        if (number==7){
            continue@outer
        }else {
            break@outer
        }
        println(number)
        number++
    }

    do {
        number++
        println(number)
    }while (number< 20)

}





