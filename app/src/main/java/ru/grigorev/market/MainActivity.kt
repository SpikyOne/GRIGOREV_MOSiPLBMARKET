package ru.grigorev.market

import android.os.Build
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.Alignment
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
                    ProductCounter(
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
fun ProductCounter(modifier: Modifier = Modifier) {
    // remember не даёт числу пересоздаться при каждой перерисовке экрана
    var count by remember { mutableStateOf(1) }

    // Можем ли уменьшать значение дальше
    val canDecrement = count > 0

    Row(verticalAlignment = Alignment.CenterVertically, modifier = modifier) {
        // Пишем в журнал новое значение: по строке видно, что состояние действительно
        // изменилось, а не просто перерисовалась картинка
        Button(
            onClick = {
                if (canDecrement) {
                    count--
                    Log.d(LOG_TAG, "Счётчик уменьшен на единицу, стало $count")
                }
            },
            enabled = canDecrement
        ) {
            Text("-")
        }

        Text(text = count.toString(), modifier = Modifier.padding(horizontal = 16.dp))

        Button(
            onClick = {
                count++
                Log.d(LOG_TAG, "Счётчик увеличен на единицу, стало $count")
            }
        ) {
            Text("+")
        }

    }

}

@Preview(showBackground = true)
@Composable
fun ProductCounterPreview() {
    MOSiPLBMARKETTheme { ProductCounter() }
}
