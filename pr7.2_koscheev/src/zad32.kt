fun main()
{
    print("x1 y1 x2 y2")
    var(x1,y1,x2,y2) = readln().split(" ").map {it.toDouble()}
    print("x3 y3 x4 y4")
    var(x3,y3,x4,y4) = readln().split(" ").map {it.toDouble()}
    var xL = maxOf(minOf(x1,x2), minOf(x3,x4))
    var xR = minOf(maxOf(x1,x2), maxOf(x3,x4))
    var yB = maxOf(minOf(y1,y2), minOf(y3,y4))
    var yT = minOf(maxOf(y1,y2), maxOf(y3,y4))
    var area = if(xR > xL && yT >yB) (xR- xL)*(yT - yB) else 0.0
    println("площадь пересечения: $area")
}