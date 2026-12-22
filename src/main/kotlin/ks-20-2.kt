class User(val name: String, var nowHP: Int, val maxHP: Int)
fun main(){
    val heal: (User) -> Unit = {it.nowHP = it.maxHP}

    val user = User("Анна", 10, 16)
    heal(user)
    println(user.nowHP)
}