enum class Patron (val namePatron: String, val impactForce: Int){
    BLUE("Синие", 5),
    GREEN("Зеленые", 10),
    RED("Красные", 20),
}
class Tank{
    companion object{
        var impactForce: Int = 0
        var namePatron: String = ""

    }

    fun armamentTypePatron(patron: Patron) = when(patron){
        Patron.BLUE -> namePatron = patron.namePatron
        Patron.GREEN -> namePatron = patron.namePatron
        Patron.RED -> namePatron = patron.namePatron
    }
    fun armamentImpactForce(patron: Patron) = when(patron){
        Patron.BLUE -> impactForce += patron.impactForce
        Patron.GREEN -> impactForce += patron.impactForce
        Patron.RED -> impactForce += patron.impactForce
    }
}
fun main(){
    val tank = Tank()
    tank.armamentTypePatron(Patron.BLUE)
    tank.armamentImpactForce(Patron.BLUE)
    tank.armamentTypePatron(Patron.GREEN)
    tank.armamentImpactForce(Patron.GREEN)
    println("Нанесён урон: ${Tank.impactForce}")
    println("Патроны: ${Tank.namePatron}")
}