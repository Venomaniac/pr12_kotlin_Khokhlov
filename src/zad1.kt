import kotlinx.coroutines.*

suspend fun click(num: Int) {
    delay(200)
    println("Нажатие $num")
}
suspend fun getData(num: Int): Int {
    delay(300)
    return (1..100).random()
}
fun main() = runBlocking {
    print("Введите N: ")
    val n = readln().toInt()
    println("\n1. Нажатия:")
    for (i in 1..3) {
        click(i)
    }
    println("\n2. Получаем данные...")
    val results = mutableListOf<Int>()
    val deferredList = List(n) { i ->
        async {
            val data = getData(i + 1)
            results.add(data)
            println("Источник ${i + 1}: $data")
        }
    }
    deferredList.awaitAll()
    println("\n3. Всего получено: ${results.size} из $n источников")
}