package ru.gitverse.olimpmobile.kotlintraining.nullsafety

/**
 * Возвращает длину строки или `null`, если строка равна `null`.
 * @param str Исходная строка (может быть `null`).
 * @return Длина строки или `null`.
 */
fun safeStringLength(str: String?): Int? {
    if (str == null) {
        println("0")
        return null
    } else {
        println(str.length)
        return str.length
    }
}

/**
 * Преобразует строку в верхний регистр или возвращает "DEFAULT".
 * @param str Исходная строка (может быть `null`).
 * @return `str` в верхнем регистре или "DEFAULT".
 */
fun getUpperCaseOrDefault(str: String?): String {
    if (str == null) {
        return "DEFAULT"
    } else {
        return str.uppercase()
    }
}

/**
 * Приводит объект к `String` и возвращает его длину.
 * @param obj Произвольный объект (может быть `null`).
 * @return Длина строки или `null`.
 */
fun safeCastToStringLength(obj: Any?): Int? {
    val str: String? = obj as? String
    return str?.length
}

/**
 * Фильтрует `null`-значения из списка.
 * @param list Список с nullable-элементами.
 * @return Список non-null элементов.
 */
fun filterNonNull(list: List<Int?>): List<Int> {
    TODO()
}

/**
 * Суммирует два числа, если они оба не `null`.
 * @param a Первое число (может быть `null`).
 * @param b Второе число (может быть `null`).
 * @return Сумма `a + b` или `null`.
 */
fun sumIfNotNull(a: Int?, b: Int?): Int? {
    TODO()
}

/**
 * Возвращает значение из `Map` по ключу в верхнем регистре.
 * @param map Исходная Map.
 * @param key Ключ (может отсутствовать в Map).
 * @return Значение в верхнем регистре или `null`.
 */
fun getUpperCaseValue(map: Map<String, String>, key: String): String? {
    TODO()
}

/**
 * Преобразует строку в целое число, игнорируя ошибки.
 * @param str Строка для парсинга.
 * @return Число или `null`.
 */
fun safeParseInt(str: String?): Int? {
    TODO()
}

/**
 * Проверяет, что строка не `null` и не пустая.
 * @return `true`, если строка содержит хотя бы один символ.
 */
fun String?.isNotNullOrEmpty(): Boolean {
    TODO()
}
