fun main (){
    var person = Person("John",30)
    person.text()
}
class Person(var name: String, var age: Int){
    fun text(){
        println("Olá, $name. Sua idade é $age.")
    }
}