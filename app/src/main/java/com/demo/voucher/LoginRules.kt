package com.demo.voucher

object LoginRules {
    const val MAX_FAILS = 5
    private val EMAIL = Regex("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}")

    /** Email đúng định dạng, bỏ qua khoảng trắng đầu cuối. */
    fun isValidEmail(email: String): Boolean = EMAIL.matches(email.trim())

    /** Mật khẩu từ 8 ký tự, có cả chữ và số. */
    fun isValidPassword(password: String): Boolean =
        password.length >= 8 && password.any { it.isLetter() } && password.any { it.isDigit() }

    /** Khoá sau 5 lần sai. */
    fun isLocked(failCount: Int): Boolean = failCount >= MAX_FAILS
}
