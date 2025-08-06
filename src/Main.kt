//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {

    //strings
    val name = "Kotlin"
    val singleChar : Char = 'A'

    //whole numbers
    val number1 : Byte = 18
    val number2 : Short = 18
    val number3 : Int = 18
    val number4 : Long = 18L

    //decimal number
    val singlePrecision :Float = 18.0F
    val doublePrecision : Double = 2.3;

    //boolean
    val isBoy = true
    val age = 18

    val controlFLow = if (isBoy) {
        println("Yes you are a boy")
        true
    }
    else if (isBoy==false){
        println("You are a girl")
        false
    }
    else {
        println("Gender Unknown")
        false
    }
    println("$controlFLow")

}