package ru.grigorev.market


import android.os.Build
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

import ru.grigorev.market.ui.theme.MOSiPLBMARKETTheme



private const val LOG_TAG = "MARKET_GRIGOREV"


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        logDeviceInfo()

        setContent {
            MOSiPLBMARKETTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ProductCounters(
                        modifier = Modifier
                            .padding(innerPadding)
                            .fillMaxSize()
                            .wrapContentSize(Alignment.Center)
                    )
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
fun ProductCounters(modifier: Modifier = Modifier) {

    // remember сохраняет состояние между рекомпозициями
    var firstCount by remember { mutableStateOf(1) }
    var secondCount by remember { mutableStateOf(5) }


    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(24.dp),
        modifier = modifier
    ) {
        Counter(
            title = "Первый счётчик",
            count = firstCount,
            onDecrement = {
                if (firstCount > 0) {
                    firstCount--
                    Log.d(LOG_TAG, "Первый счётчик уменьшен на единицу, стало $firstCount")
                }
            },
            onIncrement = {
                firstCount++
                Log.d(LOG_TAG, "Первый счётчик увеличен на единицу, стало $firstCount")
            })

        Counter(
            title = "Второй счётчик",
            count = secondCount,
            onDecrement = {
                if (secondCount > 0) {
                    secondCount--
                    Log.d(LOG_TAG, "Второй счётчик уменьшен на единицу, стало $secondCount")
                }
            },
            onIncrement = {
                secondCount++
                Log.d(LOG_TAG, "Второй счётчик увеличен на единицу, стало $secondCount")
            })
    }

}

@Composable
fun Counter(
    title: String,
    count: Int,
    onDecrement: () -> Unit,
    onIncrement: () -> Unit,
    modifier: Modifier = Modifier
) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
        modifier = modifier
    ) {

        Text(text = title)

        Row(verticalAlignment = Alignment.CenterVertically) {

            Button(onClick = onDecrement, enabled = count > 0) { Text("-") }
            Text(text = count.toString(), modifier = Modifier.padding(horizontal = 16.dp))
            Button(onClick = onIncrement) { Text("+") }

        }

    }

}


@Preview(showBackground = true)
@Composable
fun ProductCountersPreview() {
    MOSiPLBMARKETTheme { ProductCounters() }
}
