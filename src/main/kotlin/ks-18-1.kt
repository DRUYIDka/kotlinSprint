class Order(val numOrder: String){
    fun purchase(order: String){
        println("Заказан товар: $order")
    }
    fun purchase(order: List<String>){
        println("Заказаны следующие товары: ${order.joinToString(", ")}")
    }

}

fun main(){
    val order = Order("12")
    order.purchase("Кофе")
    val order2 = Order("14")
    order2.purchase(listOf("Кофе", "Сахар"))
}