enum class Gender(val nameGenderRus : String) {
    WOMEN("ж"),
    MEN("м")
}
class User(val name: String, val gender: Gender)


fun main(){
    println("Имя вводить без пробелов с большой буквы\nПол ввести одной буквой \"ж\" - если пол женский или \"м\" - если пол мужской")
    val cardIndex: MutableList <User> = mutableListOf()
    var id = 0;
    while (id!=5){
        val nameUser = readln()
        val gender = readln()
        if((gender == Gender.WOMEN.nameGenderRus || gender == Gender.MEN.nameGenderRus)) {
            if(gender == "ж")
            cardIndex.add(User(nameUser.trim(), Gender.WOMEN))
            else{
                cardIndex.add(User(nameUser.trim(), Gender.MEN))
            }
        }else{
            println("Пол введён не верно! Введите пол согласно инструкции")
            continue
        }
        id++
    }
    cardIndex.forEach { println("${it.name}, ${it.gender.nameGenderRus}")}
    }