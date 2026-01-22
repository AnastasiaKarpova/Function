fun main(){
    println(maxOfNumber(1,5,9,10,20))
    println(maxOfNumber(-20,54,33))
    println(maxOfNumber(-2,0,115))
    println(maxOfNumber())
}

fun maxOfNumber(vararg numbers:Int): Int{
    var max = 0
    for(num in numbers){
        if(num > max){
            max = num
        }
    }
    return max
}