package ru.gitverse.olimpmobile.kotlintraining.collections

/**
 * Находит пересечение двух множеств строк.
 * @param setA Первое множество.
 * @param setB Второе множество.
 * @return Множество строк, присутствующих одновременно в `setA` и `setB`.
 *         Если множества не пересекаются, возвращает пустое множество.
 */
fun findIntersection(setA: Set<String>, setB: Set<String>): Set<String> {
    TODO()
}

/**
 * Объединяет два списка, удаляя дубликаты.
 * @param list1 Первый список.
 * @param list2 Второй список.
 * @return Множество уникальных элементов из обоих списков.
 */
fun mergeUnique(list1: List<Int>, list2: List<Int>): Set<Int> {
    val unionOfLists = list1.union(list2)
    return unionOfLists
}