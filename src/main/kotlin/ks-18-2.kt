import kotlin.random.Random

open class Dice(val name: String) {
    open fun numberCameUp() {
        println("На $name выпало ...")
    }
}

class Tetrahedron(name: String) : Dice(name) {
    override fun numberCameUp() = println("На $name выпало ${Random.nextInt(1, 5)}")
}

class Cube(name: String) : Dice(name) {
    override fun numberCameUp() = println("На $name выпало ${Random.nextInt(1, 7)}")
}

class Octahedron(name: String) : Dice(name) {
    override fun numberCameUp() = println("На $name выпало ${Random.nextInt(1, 9)}")
}

fun main() {
    val polygons: List<Dice> = listOf(
        Tetrahedron("четырёхугольник"),
        Cube("шестиугольник"),
        Octahedron("восьмиугольник")
    )
    polygons.forEach { it.numberCameUp()}
}