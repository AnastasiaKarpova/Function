fun main() {
   sum(3,5,7,4,6)
}

fun sum(vararg numbers: Int){
    var result = 0;
    for(n in numbers){
        result+=n
    }
    println("Сумма равна $result")
}