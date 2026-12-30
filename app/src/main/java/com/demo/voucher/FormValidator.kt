package com.demo.voucher

object FormValidator {
    private val PHONE = Regex("0\\d{9}")

    /** Tên 2 đến 50 ký tự, không tính khoảng trắng đầu cuối. */
    fun isValidName(name: String): Boolean = name.length in 2..50

    /** Số 10 chữ số bắt đầu bằng 0; chấp nhận dạng +84. */
    fun isValidPhone(phone: String): Boolean = PHONE.matches(phone.replace(" ", ""))

    fun isValidAddress(address: String): Boolean = address.trim().length >= 10

    /** Ghi chú tối đa 200 ký tự. */
    fun isValidNote(note: String): Boolean = note.length < 200

    fun errors(form: ShippingForm): List<String> = buildList {
        if (!isValidName(form.name)) add("Họ tên không hợp lệ")
        if (!isValidPhone(form.phone)) add("Số điện thoại không hợp lệ")
        if (!isValidAddress(form.address)) add("Địa chỉ quá ngắn")
        if (!isValidNote(form.note)) add("Ghi chú quá dài")
    }
}
