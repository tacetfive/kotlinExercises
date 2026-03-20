package ru.gitverse.olimpmobile.kotlintraining.collections

/**
 * Возвращает список квадратов чётных чисел из исходного списка.
 * @param numbers Список целых чисел для обработки.
 * @return Новый список, содержащий квадраты чётных чисел в порядке их появления в исходном списке.
 *         Если список пуст, возвращает пустой список.
 */
fun squareEvenNumbers(numbers: List<Int>): List<Int> {
/*    val returnList = MutableList<Int>(0) {0}
    for (number in numbers) {
        if (number % 2 == 0) returnList.add(number*number)
//            returnList += number
    }
    //println("squareEvenNumbers: $returnList")
    return returnList */
	return numbers.filter { it % 2 == 0 }.map { it * it  }
}

/**
 * Находит минимальный и максимальный элемент в списке.
 * @param numbers Список целых чисел.
 * @return Пара `Pair<min, max>` или `null`, если список пуст.
 */
fun findMinMax(numbers: List<Int>): Pair<Int, Int>? {
//    return if ((numbers.minOrNull() != null) && (numbers.maxOrNull() != null)) {
    return if (numbers.isNotEmpty()) {
        Pair(numbers.min(), numbers.max())
    }
    else null
}

/**
 * Фильтрует список строк, оставляя элементы, начинающиеся с заглавной буквы.
 * @param words Список строк для фильтрации.
 * @return Список строк, начинающихся с заглавной буквы.
 *         Пустые строки игнорируются.
 */
fun filterUppercaseWords(words: List<String>): List<String> {
    val upperCaseWords = mutableListOf<String>()
/*    if (words.isNotEmpty()) {
        for (word in words) {
            if (word.isNotEmpty()) {
                if (('A' <= word.first()) && (word.first() <= 'Z'))
                    upperCaseWords.add(word)
            }
        }
    }
    return upperCaseWords
*/
    if (words.isEmpty()) return words 
	for (word in words) {
		if (word.isNotEmpty() && (('A' <= word.first()) && (word.first() <= 'Z')))
				upperCaseWords.add(word)
            }
    }
    return upperCaseWords
	
}
