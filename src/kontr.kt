fun main (){
     val ycheb = Array(3) { Univers()}
    try {
        for ( i in 0..2) {
            println("Введите название ${i+1} вуза/колледжа")
            ycheb[i].name = readln()!!
            println("Введите кол-во студентов ")
            ycheb[i].student = readln()!!.toInt()
            println("Гос.университет? (true/false)")
            ycheb[i].isPublic = readln()!!.toBoolean()
            if (ycheb[i].isPublic != true || ycheb[i].isPublic != false)
            {
                println(" вводите либо true либо false4")
                break;
            }
        }
    }
    catch(E: Exception)
    {
        println(" ошибка ввода данных!")
    }
    for ( i in 0..2) {
        println("Введите название ${i+1} вуза/колледжа")
        ycheb[i].name = readln()!!
        println("Введите кол-во студентов ")
        ycheb[i].student = readln()!!.toInt()
        println("Гос.университет? (true/false)")
        ycheb[i].isPublic = readln()!!.toBoolean()
    }


    print("Cписок учебных заведений")
    println("--------")
    for ( i in 0..2) {
        ycheb[i].Printinfo()
        println("Много студентов ? ${ycheb[i].Studentmnog()}")
        println("Приватный ? ${ycheb[i].IsPrivate()}")
        println("--------")
    }



}