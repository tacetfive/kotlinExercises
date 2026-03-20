package ru.gitverse.olimpmobile.kotlintraining.conditions

/**
 * Возвращает название дня недели.
 * @param dayNumber Номер дня (1-7).
 * @return Название дня или "Неверный день".
 */
fun getDayName(dayNumber: Int): String {
    TODO()
}

/**
 * Конвертирует единицы длины.
 * @param value Значение.
 * @param fromUnit Исходная единица ("km", "m", "cm").
 * @param toUnit Целевая единица ("km", "m", "cm").
 * @return Результат конвертации.
 */
fun convertLength(value: Double, fromUnit: String, toUnit: String): Double {
    TODO()
}

/**
 * Определяет тип треугольника по сторонам.
 * @return "Равносторонний", "Равнобедренный", "Разносторонний" или "Не треугольник".
 */
fun getTriangleType(a: Int, b: Int, c: Int): String {
    TODO()
}

/**
 * Возвращает сообщение для статуса заказа.
 * @param status Статус: "CREATED", "PAID", "SHIPPED", "DELIVERED", "CANCELLED".
 * @return Сообщение для пользователя.
 */
fun getOrderStatusMessage(status: String): String {
    TODO()
}

/**
 * Определяет сезон по номеру месяца (1-12).
 * @return "Зима", "Весна", "Лето", "Осень".
 */
fun getSeason(month: Int): String {
    TODO()
}

