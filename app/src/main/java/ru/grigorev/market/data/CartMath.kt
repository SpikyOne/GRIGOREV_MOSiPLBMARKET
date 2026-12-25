package ru.grigorev.market.data

object CartMath {

    // Сумма позиций: у каждой строки цена умножается на количество
    fun subtotal(items: List<CartItem>): Double = items.sumOf { it.price * it.quantity }

    // Штуки, а не строки: две пары кед в одной позиции — это два товара
    fun itemsCount(items: List<CartItem>): Int = items.sumOf { it.quantity }

    // maxOf держит итог неотрицательным: скидка больше суммы не делает магазин должником
    fun total(subtotal: Double, delivery: Double, discount: Double = 0.0): Double =
        maxOf(0.0, subtotal + delivery - discount)

}


object PriceFormatter {

    // Рубли без копеек, тысячи разделены пробелом: 12990.0 превращается в «₽12 990»
    fun format(value: Double): String {
        val rubles = Math.round(value).toString()
        // Переворот нужен потому, что разряды считают справа налево
        return "₽" + rubles.reversed().chunked(3).joinToString(" ").reversed()
    }
}
