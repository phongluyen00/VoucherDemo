package com.demo.voucher

object VoucherCalculator {
    private const val DISCOUNT_DIVISOR = 10L // giảm 10%
    private const val MAX_DISCOUNT = 20_000L

    private val VALID_CODE = Regex("[A-Za-z0-9]+")

    /** Mã hợp lệ: không rỗng, chỉ gồm chữ cái không dấu và chữ số. */
    fun isValidCode(voucherCode: String?): Boolean =
        voucherCode != null && VALID_CODE.matches(voucherCode)

    /** Trả về số tiền được giảm (VNĐ): 10% đơn hàng, tối đa 20.000. */
    fun calculateDiscount(orderTotal: Long, voucherCode: String?): Long {
        if (orderTotal <= 0L || !isValidCode(voucherCode)) return 0L
        return minOf(orderTotal / DISCOUNT_DIVISOR, MAX_DISCOUNT)
    }
}
