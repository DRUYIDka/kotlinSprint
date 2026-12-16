enum class Gender(val nameGenderRus : String) {
    WOMEN("ж"),
    MEN("м")
}
class User(val name: String, val gender: String)


fun main(){
    println("Имя вводить без пробелов с большой буквы\nПол ввести одной буквой \"ж\" - если пол женский или \"м\" - если пол мужской")
    var nameUser: String = ""
    var gender: String = ""
    val cardIndex: MutableList <User> = mutableListOf()
    var id = 0;
    while (id!=5){
        nameUser = readln()
        gender = readln()
        if((gender == Gender.WOMEN.nameGenderRus || gender == Gender.MEN.nameGenderRus)) {
            cardIndex.add(User(nameUser.trim(), gender))
        }else println("Пол введён не верно! Введите пол согласно инструкции")
        id++
    }
    cardIndex.forEach { println("${it.name}, ${it.gender}")}
    }