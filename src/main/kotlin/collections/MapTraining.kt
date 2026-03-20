package ru.gitverse.olimpmobile.kotlintraining.collections

/**
 * Группирует слова по их длине.
 * @param words Список строк для группировки.
 * @return Map, где ключ — длина слова, значение — список слов этой длины.
 *         Если список пуст, возвращает пустую Map.
 */
fun groupByLength(words: List<String>): Map<Int, List<String>> {
//    val sortedWords: Map<Int, String> = words.associateWith { it.length }
    val sortedWords: Map<Int, List<String>> = words.groupBy { it.length } // empty map passed!!!
    return sortedWords
}

/**
 * Подсчитывает частоту вхождения каждого элемента в списке.
 * @param items Список строк для анализа.
 * @return Map, где ключ — элемент списка, значение — количество его вхождений.
 *         Если список пуст, возвращает пустую Map.
 */
fun countFrequency(items: List<String>): Map<String, Int> {
//    val mapOccurancies = mutableMapOf<String, Int>()
//    if (items.isNotEmpty()) {
    val mapOccurancies: Map<String, Int> = items.groupingBy { it }.eachCount()
    return mapOccurancies
}

/**
 * Преобразует Map в список строк формата "Ключ: Значение".
 * @param map Исходная Map для преобразования.
 * @return Список строк, где каждый элемент соответствует паре ключ-значение из Map.
 *         Если Map пуста, возвращает пустой список.
 */
fun mapToStringList(map: Map<String, Int>): List<String> {
    TODO()
}

/**
 * Объединяет две Map, отдавая приоритет значениям из второй Map при совпадении ключей.
 * @param map1 Первая Map.
 * @param map2 Вторая Map (приоритетная).
 * @return Новая Map, объединяющая все пары ключ-значение из обеих Map.
 */
fun mergeMaps(map1: Map<String, Int>, map2: Map<String, Int>): Map<String, Int> {
    val map3 = map1 + map2
    return map3
}

/**
 * Инвертирует Map, меняя ключи и значения местами.
 * @param map Исходная Map для инвертирования.
 * @return Новая Map, где ключи — это значения исходной Map, а значения — ключи исходной.
 *         Если значения дублируются, сохраняется последний встреченный ключ.
 */
fun invertMap(map: Map<String, Int>): Map<Int, String> {
//    val invertedMap = map.entries.associateBy({ it.value }, { it.key })
    val invertedMap = map.entries.associateBy({ it.value }, { it.key })
    return invertedMap
}