fun main()
{
    print("введите a,b,c:")
    var(a,b,c) = readln().split(" ").map {it.toDouble()}
    var d = b*b-4*a*c
    var realRoots =0
    when
    {
        d<0 -> realRoots=0
        d==0.0 -> {
            var t = -b/(2*a)
            when
            {
             t >0 -> realRoots=2
             t==0.0 -> realRoots =1
             else -> realRoots =0
            }
        }
        else ->{
            var t1 = (-b - Math.sqrt(d))/(2*a)
            var t2 = (-b + Math.sqrt(d))/(2*a)
            if(t1>0) realRoots +=2
            if(t2>0) realRoots +=2
            if(t1==0.0 || t2==0.0) realRoots=1
        }
    }
    println("число действительных корней биквадратного уравнения : $realRoots")

}
