import kotlinx.coroutines.*

suspend fun fUserRepos(userName: String): Int {
    delay(500)
    return (10..100).random()
}

suspend fun main() = coroutineScope {
    print("Введите имя пользователя GitHub: ")
    val username = readln().trim()
    print("Введите токен: ")
    val token = readln().trim()
    if (username.isEmpty() || token.isEmpty()) {
        println("Ошибка: Все поля должны быть заполнены!")
        return@coroutineScope
    }
    println("\nЗагрузка данных для $username...")
    val members = listOf(
        "developer1", "developer2", "developer3",
        "developer4", "developer5", "developer6"
    )
    println("\nПараллельная загрузка данных о репозиториях:")
    val startTime = System.currentTimeMillis()
    val results = members.map { member ->
        async {
            val repos = fUserRepos(member)
            println("   $member: $repos репозиториев")
            member to repos
        }
    }.awaitAll()
    val endTime = System.currentTimeMillis()
    val sortedResults = results.sortedByDescending { it.second }
    println("\nОтсортированный список")
    sortedResults.forEachIndexed { index, (member, repos) ->
        println("${index + 1}. $member - $repos репозиториев")
    }
    println("Всего участников: ${sortedResults.size}")
    println("Время загрузки: ${endTime - startTime} мс")
}