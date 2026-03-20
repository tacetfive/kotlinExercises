package ru.gitverse.olimpmobile.kotlintraining.primitives

/**
 * Метод должен сортировать входящий массив
 * по возрастранию пузырьковым методом
 *
 * @param valuesArray массив для сортировки
 * @return отсортированный массив
 */
fun sort(valuesArray: IntArray): IntArray {
    TODO()
}

/**
 * Метод должен возвращать максимальное
 * значение из введенных. Если входящие числа
 * отсутствуют - вернуть 0
 *
 * @param values входящие числа
 * @return максимальное число или 0
 */
fun maxValue(vararg values: Int): Int {
    TODO()
}

/**
 * Переставить элементы массива
 * в обратном порядке
 *
 * @param array массив для преобразования
 * @return входящий массив в обратном порядке
 */
fun reverse(array: IntArray): IntArray {
    TODO()
}

/**
 * Метод должен вернуть массив,
 * состоящий из чисел Фибоначчи
 *
 * @param numbersCount количество чисел Фибоначчи,
 * требуемое в исходящем массиве.
 * Если numbersCount < 1, исходный
 * массив должен быть пуст.
 * @return массив из чисел Фибоначчи
 */
fun fibonacciNumbers(numbersCount: Int): IntArray {
   // var fibArray = intArrayOf()
    if (numbersCount < 1)
        return fibArray
    var fib0 = 0
    var fib1 = 1
    var fibArray = Array<Int>(numbersCount) { fib0, fib1 -> 
		val result = fib0 + fib1
		if (i == 0) result = 0
        fib0 = fib1
		fib1 = result
		result
	}
    return fibArray
}

/**
 * В данном массиве найти максимальное
 * количество одинаковых элементов.
 *
 * @param array массив для выборки
 * @return количество максимально встречающихся
 * элементов
 * how to create pairs <element : quantity of repeats>
 */
/*
fun maxCountSymbol(array: IntArray): Int { //891ms for 3 tests
    var maxRepeats: Int = 0
    for (i in 0..<array.size ) {
        var maxRepeatsLocal: Int = 0
        for (j in i..<array.size ) {
            if (array[j] == array[i]) {
                maxRepeatsLocal++
            }
        }
        if (maxRepeatsLocal > maxRepeats) {
            maxRepeats = maxRepeatsLocal
        }
    }
    println("$maxRepeats\n")
    return maxRepeats
} */
fun maxCountSymbol(array: IntArray): Int { //521ms for 3 tests
    var maxRepeats: Int? = 0
    val occurMap: MutableMap<Int, Int> = mutableMapOf()
// same: val occurMap = mutableMapOf<Int, Int>()
/*   for (i in array) {
        occurMap[i] = (occurMap[i] ?: 0) + 1
    }*/
   /* expression mutableMap[i] = (mutableMap[i] ?: 0) + 1
    * is a way to increment a counter in a mutable map, handling cases
    * where the key might not yet exist. */
    for (i in array) {
        val counter = occurMap.getOrDefault(i, 0)
        occurMap[i] = counter + 1 // [i] is key access.
    }
    maxRepeats = occurMap.maxOfOrNull { it.value } // or using .maxOfOrNull ????
    println("$maxRepeats\n")
    if (maxRepeats != null) {
        return maxRepeats
    } else {
        return 0
    }
}
