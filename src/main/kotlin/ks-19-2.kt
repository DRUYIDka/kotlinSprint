enum class Category(val displayName: String) {
    CLOTHES("Одежда"),
    OFFICE_SUPPLIES("Канцелярские товары"),
    OTHER("Разное");

    fun formatInfo(): String = displayName
}

class Product(val name: String, val id: String, val category: Category){
    fun infoProduct() = "Название: $name\nId: $id\nКатегория: ${category.formatInfo()}"
}

fun main(){
    val cloth = Product("Худи", "12r", Category.CLOTHES)
    println(cloth.infoProduct())
    val pen = Product("Ручка шариковая синяя", "3r", Category.OFFICE_SUPPLIES)
    println(pen.infoProduct())
    val tv = Product("Телевизор 32 дюйма", "6r", Category.OTHER)
    println(tv.infoProduct())
}