package com.example.myfirstproject

//open - означает, что от класса Employee можно наследоваться
open class Employee {
    fun work() {
        println("Усердно работаю")
    }

    open fun haveLunch() {
        println("Иду на обед в 13.00")
    }

    open fun goHome() {
        println("Иду домой в 19.00")
    }
}

//По-хорошему перечисленные ниже классы нужно отделить по-каждому файлу
class Programmer() : Employee() {
    override fun haveLunch() {
        super.haveLunch()
        println("А потом еще и за кофеечком")
    }
}
class Designer : Employee() {
    override fun haveLunch() {
        println("Иду на обед в 15.00")
    }
}
class Teamlead : Employee() {
    override fun haveLunch() {
        println("Сегодня пропущу обед")
    }
}
class Cook : Employee() {
    override fun haveLunch() {
        println("А я попозже поем, нужно накормить моих ребят!")
    }
    override fun goHome() {
        println("Ухожу на работу после того, как все покушают %)")
    }
    //Собственный метод
    fun sayJustDoIt(){
        val arraySay = arrayOf("Ты сможешь это сделать!","Съешь все мои поварешки!","Я тебя люблю!")
        for (elem in arraySay){
            println(elem)
        }
    }
}

// TODO здесь можно создать новый класс, который будет наследоваться от класса Employee. Не забудьте переопределить методы haveLunch() и goHome()
