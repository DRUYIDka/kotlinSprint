fun main() {
    val printGreeting: (String) -> String = { username -> "С наступающим Новым Годом, $username!" }
    println(printGreeting("Анна"))
}