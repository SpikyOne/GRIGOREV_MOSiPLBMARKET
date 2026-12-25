package ru.grigorev.market


import android.os.Build
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import ru.grigorev.market.data.CartItem
import ru.grigorev.market.data.CartMath
import ru.grigorev.market.data.PriceFormatter
import ru.grigorev.market.data.SortMode
import ru.grigorev.market.data.applySort
import ru.grigorev.market.data.catalog
import ru.grigorev.market.data.categories
import ru.grigorev.market.ui.components.CounterActionButton
import ru.grigorev.market.ui.screens.auth.SignInScreen
import ru.grigorev.market.ui.theme.MOSiPLBMARKETTheme


private const val LOG_TAG = "MARKET_GRIGOREV"


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        // Первая проверка: список из пакета data виден из экрана
        Log.d(LOG_TAG, "товаров в каталоге: ${catalog.size}")

        // filter оставляет часть списка, map превращает каждый товар в его название
        val hits = catalog.filter { it.isPopular }
        Log.d(LOG_TAG, "хиты продаж: ${hits.map { it.name }}")

        // Граница доступной цены: ниже неё товар попадает в подборку
        val affordable = catalog.filter { it.price < 9000.0 }
        Log.d(LOG_TAG, "доступных: ${affordable.size} из ${catalog.size}")

        Log.d(LOG_TAG, "от дешёвых: ${applySort(catalog, SortMode.PriceAsc).map { it.name }}")

        // sumOf проходит список и складывает по одному числу с каждого товара
        Log.d(LOG_TAG, "каталог стоит: ${catalog.sumOf { it.price }}")

        // groupBy возвращает не список, а словарь: ключ — слаг категории, значение — список товаров
        val byCategory = catalog.groupBy { it.categorySlug }
        Log.d(LOG_TAG, "по категориям: ${byCategory.mapValues { it.value.size }}")

        // Для каждой пары «ключ — товары» берём название из словаря, а если его там нет — "Разное"
        byCategory.forEach { (slug, items) ->
            // Слаг ведёт к категории, категория — к ключу, ключ — к тексту из словаря
            val category = categories.firstOrNull { it.slug == slug }
            val title = if (category != null) getString(category.titleRes) else getString(R.string.category_other)
            Log.d(LOG_TAG, "$title: ${items.size}")
        }

        // Две позиции: первого товара две пары, второго одна — количество по умолчанию
        val cart = listOf(
            CartItem(id = "c1", productId = catalog[0].id, quantity = 2, price = catalog[0].price),
            CartItem(id = "c2", productId = catalog[1].id, price = catalog[1].price),
        )
        Log.d(LOG_TAG, "позиций в корзине: ${cart.size}")

        val sum = CartMath.subtotal(cart)
        Log.d(LOG_TAG, "штук: ${CartMath.itemsCount(cart)}, сумма: $sum")

        // Цена доставки вашего магазина: в ЛР-О-05 она встанет в панель итогов корзины
        val delivery = 400.0
        Log.d(LOG_TAG, "итог: ${CartMath.total(sum, delivery)}")

        Log.d(LOG_TAG, "к оплате: ${PriceFormatter.format(CartMath.total(sum, delivery))}")
        Log.d(LOG_TAG, "цена с копейками: ${PriceFormatter.format(4726.6)}")


        enableEdgeToEdge()
        logDeviceInfo()

        setContent {
            MOSiPLBMARKETTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        SignInScreen(
                            // Переключаем руками: в ЛР-О-06 путь будет задавать граф навигации
                            onBack = { Log.d(LOG_TAG, "назад: пока возвращаться некуда") },
                            onSignedIn = { Log.d(LOG_TAG, "вход: данные приняты") },
                            onCreateAccount = { Log.d(LOG_TAG, "переход: создать пользователя") },
                            onForgotPassword = { Log.d(LOG_TAG, "переход: восстановить пароль") },
                        )

                    }
                }
            }
        }

    }

    private fun logDeviceInfo() {
        Log.d(LOG_TAG, "Экран создан")
        Log.d(LOG_TAG, "=== ИНФОРМАЦИЯ ОБ УСТРОЙСТВЕ ===")
        Log.d(LOG_TAG, "Устройство: ${Build.MANUFACTURER} ${Build.MODEL}")
        Log.d(LOG_TAG, "Система: Android ${Build.VERSION.RELEASE}, API ${Build.VERSION.SDK_INT}")
        Log.d(LOG_TAG, "Сборка: $packageName, minSdk ${applicationInfo.minSdkVersion}")
        Log.d(LOG_TAG, "Отпечаток сборки системы: ${Build.FINGERPRINT}")
    }

}


@Composable
fun WaterIntakeScreen(modifier: Modifier = Modifier) {

    // remember сохраняет состояние между рекомпозициями
    var morningCount by remember { mutableStateOf(1) }
    var eveningCount by remember { mutableStateOf(5) }

    val morningMin = 0
    val morningMax = 4

    val eveningMin = 0
    val eveningMax = 6

    // Общее значение для всех счётчиков
    val totalCount = morningCount + eveningCount

    val totalUnit = when (totalCount) {
        1 -> "стакан"
        in 2..4 -> "стакана"
        else -> "стаканов"
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {

        Text(
            text = "Стаканы воды",
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(28.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(18.dp),
        ) {

            Counter(
                title = "До обеда:",
                count = morningCount,

                onDecrement = {
                    if (morningCount > morningMin) {
                        morningCount--
                        Log.d(LOG_TAG, "Первый счётчик уменьшен на единицу, стало $morningCount")
                    }
                },

                minValue = morningMin,
                maxValue = morningMax,

                onIncrement = {
                    if (morningCount < morningMax) {
                        morningCount++
                        Log.d(LOG_TAG, "Первый счётчик увеличен на единицу, стало $morningCount")
                    }
                },

                modifier = Modifier.weight(1f)
            )

            Counter(
                title = "После обеда:",
                count = eveningCount,

                onDecrement = {
                    if (eveningCount > eveningMin) {
                        eveningCount--
                        Log.d(LOG_TAG, "Второй счётчик уменьшен на единицу, стало $eveningCount")
                    }
                },

                minValue = eveningMin,
                maxValue = eveningMax,

                onIncrement = {
                    if (eveningCount < eveningMax) {
                        eveningCount++
                        Log.d(LOG_TAG, "Второй счётчик увеличен на единицу, стало $eveningCount")
                    }
                },

                modifier = Modifier.weight(1f)

            )

        }

        Spacer(modifier = Modifier.height(24.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.medium,
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),

                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    text = "ВСЕГО ЗА ДЕНЬ",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )

                Text(
                    text = "$totalCount $totalUnit",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        }

    }

}

@Composable
fun Counter(
    title: String,
    count: Int,
    minValue: Int,
    maxValue: Int,
    onDecrement: () -> Unit,
    onIncrement: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 12.dp),

            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center,
            )

            Text(
                text = count.toString(),
                style = MaterialTheme.typography.displaySmall,
                color = MaterialTheme.colorScheme.primary
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                CounterActionButton(
                    symbol = "−",
                    enabled = count > minValue,
                    onClick = onDecrement
                )

                CounterActionButton(
                    symbol = "+",
                    enabled = count < maxValue,
                    onClick = onIncrement
                )
            }

            Text(
                text = "Предел: $minValue–$maxValue",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
