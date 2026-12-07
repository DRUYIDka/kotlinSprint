enum class Fish {
    GUPPY,
    ANGELFISH,
    GOLDFISH,
    SIAMESE_FIGHTING_FISH,
}

fun main(){
    println("Вы можете добавить следующих рыбок в свой аквариум:")
    Fish.entries.forEach { println(it) }
}