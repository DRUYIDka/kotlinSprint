class User(val name: String, val isCheckKey: Boolean)
fun main(){
    val checkOpen: (User) -> String = {
        if(it.isCheckKey) "Игрок открыл дверь"
        else "Дверь заперта"
    }
    val user = User("Анна", false)
    println(checkOpen(user))
}