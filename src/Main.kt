fun main() {

    sayHello("Michael",22)

    val hasInternetConnection = false

    if (hasInternetConnection){
        getData("Some data")
    }
    else {
        showMessage()
    }

    getMaxInteger(2,3)
    sendMessage(name= "Michael",message = "I want to sleep for some minutes.")
    println("The sum is ${sumOne(1,2,3,4,5,5,6,7,7)}")
    println("The sum is ${printNumbers(1,2,3,4,5,5,6,7,7)}")
}

fun sendMessage(name: String = "User", message: String = ""){
    println{"Hello $name, your message is $message"}
}

fun sumOne (vararg numbers: Int ): Int{
    var sum = 0
    for (number in numbers){
        sum += number
    }
    return sum
}

fun printNumbers(vararg  numbers: Int){
    numbers.forEach { println(it) }
}

fun sayHello(name:String, age:Int){
    println("Hello $name!, You age is $age")
}

fun getData(data:String){
    println("Your data is ")
}

fun showMessage(){
    println("There is no internet.")
}

fun getMaxInteger(a:Int,b:Int):Int {
    val max = if (a>b) a else b
    return  max
}

