package com.demo.voucher

object ProfileRules {
    const val MIN_AGE = 13

    /** Tên hiển thị 2 đến 30 ký tự, không tính khoảng trắng đầu cuối. */
    fun isValidName(name: String): Boolean = name.trim().length in 2..30

    /** Đủ 13 tuổi. Năm sinh bỏ trống hoặc không phải số thì không hợp lệ. */
    fun isValidBirthYear(text: String, currentYear: Int): Boolean {
        val year = text.trim().toIntOrNull() ?: return false
        return year >= 1900 && currentYear - year >= MIN_AGE
    }
}
