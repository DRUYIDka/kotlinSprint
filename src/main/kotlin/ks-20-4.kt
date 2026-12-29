fun main(){
    val list = listOf("а1", "б2", "в3", "г4", "д5", "е6")
    val mapPrint = list.map {name -> { println("Нажат элемент $name")}}
    mapPrint.forEachIndexed { index, action ->  if(index % 2 != 0 ){action()} }
}