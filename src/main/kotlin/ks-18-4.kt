abstract class Parcel {
    abstract fun surfaceArea(): Double
}

class Cube(val ribLength: Double) : Parcel() {
    override fun surfaceArea(): Double = 6 * (ribLength * ribLength)
}

class Rectangle(val length: Double, val width: Double, val height: Double) : Parcel() {
    override fun surfaceArea(): Double = 2 * (length * width + width * height + length * height)
}

fun main() {

    val ribLength = 3.0
    val cube = Cube(ribLength)
    println("Площадь 1 посылки: ${cube.surfaceArea()}")

    val length = 3.0
    val width = 4.0
    val height = 5.0
    val rectangle = Rectangle(length, width, height)
    println("Площадь 2 посылки: ${rectangle.surfaceArea()}")


}
