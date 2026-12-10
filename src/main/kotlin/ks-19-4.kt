enum class Patron (val namePatron: String, val impactForce: Int){
    BLUE("Синие", 5),
    GREEN("Зеленые", 10),
    RED("Красные", 20),
}
class Tank{
    var patronInfo: Patron? = null
        private set

    fun armamentTypePatron(patron: Patron){
        patronInfo = patron
    }

    fun shot(){
        val patron = patronInfo ?: return
        println("Нанесён урон: ${patron.impactForce}")
    }
}
fun main(){
    val tank = Tank()
    tank.armamentTypePatron(Patron.BLUE)
    tank.shot()
    tank.armamentTypePatron(Patron.GREEN)
    tank.shot()

}