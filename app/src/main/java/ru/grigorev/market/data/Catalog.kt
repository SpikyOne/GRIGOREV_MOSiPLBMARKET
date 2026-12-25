package ru.grigorev.market.data

import ru.grigorev.market.R

data class Product(
    val id: String,
    val name: String,
    val price: Double,
    val categorySlug: String = "",
    val image: String = "",
    val isPopular: Boolean = false,
)

// В корзине лежит не товар, а позиция: сколько штук и по какой цене положили
data class CartItem(
    val id: String,
    val productId: String,
    // Количество по умолчанию — одна штука, цена подставляется при добавлении
    val quantity: Int = 1,
    val price: Double = 0.0,
)

// Каталог пока лежит в коде: настоящие товары приедут с сервера в ЛР-О-07
val catalog = listOf(
    Product(id = "p01", name = "Nike Air Max 270", price = 12990.0, categorySlug = "outdoor", isPopular = true),
    Product(id = "p02", name = "Nike Court Vision Low", price = 7490.0, categorySlug = "tennis"),
    Product(id = "p03", name = "Adidas Ultraboost 22", price = 15990.0, categorySlug = "running"),
    Product(id = "p04", name = "Puma Smash v2", price = 4990.0, categorySlug = "outdoor"),
    Product(id = "p05", name = "Asics Gel-Game 9", price = 8990.0, categorySlug = "tennis", isPopular = true),
    Product(id = "p06", name = "New Balance 574", price = 9990.0, categorySlug = "lifestyle"),
)

// Категория помнит не название, а ключ: сам текст лежит в словаре интерфейса
// и потому переводится вместе с остальным экраном
val categories = listOf(
    Category(id = "c1", slug = "outdoor", titleRes = R.string.category_outdoor),
    Category(id = "c2", slug = "tennis", titleRes = R.string.category_tennis),
    Category(id = "c3", slug = "running", titleRes = R.string.category_running),
)

data class Category(
    val id: String,
    val slug: String,
    val titleRes: Int = 0,
)

// Три порядка, в которых покупатель смотрит каталог
enum class SortMode { Popular, PriceAsc, PriceDesc }

// Ещё одно преобразование списка: на входе список, на выходе новый список,
// сам каталог при этом не меняется
fun applySort(items: List<Product>, mode: SortMode): List<Product> = when (mode) {
    SortMode.Popular -> items.sortedByDescending { it.isPopular }
    SortMode.PriceAsc -> items.sortedBy { it.price }
    SortMode.PriceDesc -> items.sortedByDescending { it.price }
}
