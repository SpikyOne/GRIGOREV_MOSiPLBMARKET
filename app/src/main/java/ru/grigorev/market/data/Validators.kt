package ru.grigorev.market.data

// object, а не class
// экземпляр один на всё приложение, среда создаёт его сама при первом обращении
object Validators {

    // Шесть - это минимум сервера. Больше ставить нельзя: клиент не имеет
    // права отказывать в пароле, который сервер принимает.
    fun isPasswordValid(password: String): Boolean {
        return password.length >= 6
    }


    fun isEmailValid(email: String): Boolean {

        // Пробелы по краям и заглавные буквы чиним
        val normalized = email.trim().lowercase()
        // Второй аргумент – что вернуть, если знака «@» в строке нет вовсе
        val name = normalized.substringBefore("@", "")
        val domain = normalized.substringAfter("@", "")

        // Список отказов сверху вниз
        if (name.isEmpty() || domain.isEmpty()) return false
        return domain.contains(".") && !domain.startsWith(".") && !domain.endsWith(".")

    }

}
