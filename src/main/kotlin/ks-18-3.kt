abstract class Pet(val name: String) {
    abstract fun food(): String
    fun sleep() = "спит"
}

class Fox(name: String) : Pet(name) {
    override fun food() = "ест ягоды"
}

class Dog(name: String) : Pet(name) {
    override fun food() = "ест кости"
}

class Cat(name: String) : Pet(name) {
    override fun food() = "ест рыбу"
}


fun main() {
    val petList: List<Pet> = listOf(
        Fox("лисёнок"),
        Dog("щенок"),
        Cat("котёнок")

    )

    for (p in petList) {
        println("${p.name} -> ${p.food()}")
        println("${p.name} -> ${p.sleep()}")
    }
}