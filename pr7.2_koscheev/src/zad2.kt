import kotlin.math.max
import kotlin.math.min
import kotlin.math.pow
fun main()
{
    println("введите х: ")
    var x = readln()!!.toDouble()
    println("введите y: ")
    var y = readln()!!.toDouble()
    var z1 = (min(x,y)+0.5)/(1+max(x,y).pow(2))
    println("zad2.1 = $z1")
    var z2 = if(x<0) max(x,y) else min(x,y)
    println("zad2.2 = $z2")
    var z3 = if(y>=0) min(x,y) else max(x.pow(2) , y.pow(2))
    println("zad2.3 = $z3")
}