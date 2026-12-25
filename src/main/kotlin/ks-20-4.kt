fun main(){
    val list = listOf("а", "б", "в", "г", "д", "е")
    val endList = mutableListOf<String>()
    for (i in list){
        if(list.indexOf(i) % 2 == 0){
            endList.add(i)
        }
    }
    println(endList.map {"Нажат элемент $it" })
}