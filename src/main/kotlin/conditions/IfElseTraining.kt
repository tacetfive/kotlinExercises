package ru.gitverse.olimpmobile.kotlintraining.conditions

/**
 * Определяет категорию возраста.
 * @param age Возраст для проверки.
 * @return Строка с названием категории.
 * @throws IllegalArgumentException Если возраст отрицательный.
 */
fun getAgeCategory(age: Int): String {
    TODO()
}

/**
 * Возвращает период суток по часу (0-23).
 * @param hour Час дня (0-23).
 * @return "Ночь" (0-5), "Утро" (6-11), "День" (12-17), "Вечер" (18-23).
 * @throws IllegalArgumentException Если hour не в диапазоне 0-23.
 */
fun getDayPeriod(hour: Int): String {
    TODO()
}

/**
 * Преобразует числовую оценку (0-100) в буквенную:
 * A (90-100), B (80-89), C (70-79), D (60-69), F (0-59).
 * @param score Оценка (0-100).
 * @return Буквенное обозначение.
 */
fun getGrade(score: Int): String {
    TODO()
}

/**
 * Проверяет, является ли год високосным.
 * Правила: год кратен 4, но не кратен 100, либо кратен 400.
 * @param year Год для проверки.
 * @return true, если год високосный.
 */
fun isLeapYear(year: Int): Boolean {
    TODO()
}