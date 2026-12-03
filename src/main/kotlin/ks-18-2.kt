import kotlin.random.Random

abstract class Dice(val name: String, val endNumber: Int) {
   fun numberCameUp() = println("На $name выпало ${Random.nextInt(1, endNumber)}")
}

class Tetrahedron(name: String, endNumber: Int) : Dice(name, endNumber)
class Cube(name: String, endNumber: Int) : Dice(name, endNumber)
class Octahedron(name: String, endNumber: Int) : Dice(name, endNumber)
fun main() {
    val polygons: List<Dice> = listOf(
        Tetrahedron("четырёхугольник", 5),
        Cube("шестиугольник", 7),
        Octahedron("восьмиугольник", 9)
    )
    polygons.forEach { it.numberCameUp()}
}