package com.demo.voucher

object ShippingCalculator {
    const val FEE = 30_000L
    private const val FREE_FROM = 500_000L

    /** Miễn phí giao hàng cho đơn từ 500.000; giỏ rỗng không tính phí. */
    fun fee(subtotal: Long): Long = when {
        subtotal <= 0L -> 0L
        subtotal > FREE_FROM -> 0L
        else -> FEE
    }
}
