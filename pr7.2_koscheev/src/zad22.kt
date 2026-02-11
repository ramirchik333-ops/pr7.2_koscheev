import kotlin.math.*
fun main()
{
    print("введите целое к: ")
    var k = readln()!!.toInt()
    print("введите целое l: ")
    var l = readln()!!.toInt()
    print("введите целое m: ")
    var m = readln()!!.toInt()
    print("введите целое x: ")
    var x = readln()!!.toDouble()
    var minVal = min(k,l)
    var maxVal = max(k,l)
    var y = when
    {
     m == minVal -> sin(abs(x))/sqrt(x*x+1)
     m == maxVal -> abs(x) * ln(1+x)
     m in minVal..maxVal -> x*x+x+0.01
     else -> -1.0
    }
    var z = y*y*y*y -y*y +5.0
    println("y = $y")
    println("z=$z")
}