class Screen {
    private fun draw(name: String, x: Number, y: Number) = "$name ($x; $y)"
    fun drawCircle(x: Int, y: Int): String = draw("Круг", x, y)
    fun drawCircle(x: Int, y: Float): String = draw("Круг", x, y)
    fun drawCircle(x: Float, y: Float): String = draw("Круг", x, y)
    fun drawCircle(x: Float, y: Int): String = draw("Круг", x, y)
    fun drawSquare(x: Int, y: Int): String = draw("Квадрат", x, y)
    fun drawSquare(x: Int, y: Float): String = draw("Квадрат", x, y)
    fun drawSquare(x: Float, y: Float): String = draw("Квадрат", x, y)
    fun drawSquare(x: Float, y: Int): String = draw("Квадрат", x, y)
    fun drawPoint(x: Int, y: Int): String = draw("Точка", x, y)
    fun drawPoint(x: Int, y: Float): String = draw("Точка", x, y)
    fun drawPoint(x: Float, y: Float): String = draw("Точка", x, y)
    fun drawPoint(x: Float, y: Int): String = draw("Точка", x, y)

}

fun main() {
    val screen = Screen()
    val shapes = listOf(screen.drawCircle(2, 3), screen.drawSquare(2.0f, 3.0f), screen.drawPoint(7, 8))
    shapes.forEach { println(it) }
}