fun main()
{
 print("введите x: ")
 var x = readln()!!.toDouble()
    print("введите y: ")
    var y = readln()!!.toDouble()
    if(x>1 && y>2)
    {
        println("ошибка")
    }
    else if(x==y)
    {
        println("координаты относятся к области а")
    }
    else if(x <=0.25 && y <=2)
    {
        println("координаты относятся к области б")
    }
    else
    {
        println("координаты относятся к области в")
    }
}