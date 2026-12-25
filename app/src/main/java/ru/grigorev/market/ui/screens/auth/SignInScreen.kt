package ru.grigorev.market.ui.screens.auth

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.grigorev.market.data.Validators


private val Accent = Color(0xFF9E77ED)




// Четыре параметра - это выходы с экрана: назад, дальше, регистрация, забыл пароль.
@Composable
fun SignInScreen(
    onBack: (() -> Unit)?,
    onSignedIn: () -> Unit,
    onCreateAccount: () -> Unit,
    onForgotPassword: () -> Unit,
) {

    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }


    val emailError: String? =
        if (Validators.isEmailValid(email)) null
        else "Проверьте адрес. В нём не хватает деталей"

    val passwordError: String? =
        if (Validators.isPasswordValid(password)) null
        else "Пароль пока слишком короткий. Добавьте ещё символов"

    // Обе проверки сразу: кнопка гаснет, пока хоть одна не сошлась
    val canSignIn = Validators.isEmailValid(email) && Validators.isPasswordValid(password)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp),
    ) {

        if (onBack != null) {
            IconButton(onClick = onBack) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                    contentDescription = "Назад",
                )
            }
        }

        Spacer(modifier = Modifier.height(28.dp))
        Text(text = "Привет!", fontSize = 32.sp, fontWeight = FontWeight.ExtraBold)
        Spacer(modifier = Modifier.height(8.dp))

        Text(text = "Заполните свои данные", fontSize = 14.sp, color = Color(0xFF6A6A6A))
        Spacer(modifier = Modifier.height(36.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
        )
        Text(
            text = emailError ?: "Введите адрес вида name@example.com",
            color = if (emailError != null) Color(0xFFF0637C) else Color(0xFF9AA3AD),
            fontSize = 12.sp,
        )
        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Пароль") },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth(),
        )
        Text(
            text = passwordError ?: "Минимум 6 символов",
            color = if (passwordError != null) Color(0xFFF0637C) else Color(0xFF9AA3AD),
            fontSize = 12.sp,
        )

        TextButton(onClick = onForgotPassword, modifier = Modifier.align(Alignment.End)) {
            Text("Восстановить", color = Accent)
        }

        Button(
            onClick = onSignedIn,
            enabled = canSignIn,
            colors = ButtonDefaults.buttonColors(containerColor = Accent),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
        ) {
            Text("Войти")
        }

        Spacer(modifier = Modifier.height(24.dp))
        TextButton(
            onClick = onCreateAccount,
            modifier = Modifier.align(Alignment.CenterHorizontally),
        ) {
            Text("Вы впервые? Создать пользователя", color = Accent)
        }

    }

}


// Предпросмотр рисует экран, не запуская приложение. Обработчики ему не нужны:
// пустые скобки - это функция, которая ничего не делает, а onBack отдан как null
@Preview(showBackground = true)
@Composable
private fun SignInScreenPreview() {
    SignInScreen(
        onBack = null,
        onSignedIn = {},
        onCreateAccount = {},
        onForgotPassword = {},
    )
}
