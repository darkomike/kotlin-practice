fun main(args: Array<String>) {

    var number = 1
    val lastNumber = 20
    var evenNumberCount = 0

    while (number <= lastNumber){
        number++

        if(!isEvenNumber(number)){
            continue
        }
        evenNumberCount++
        println("Even number: $number")
    }
    println("Even number count: $evenNumberCount")

}


fun isEvenNumber(number: Int): Boolean = (2%number)==0




