package com.demo.voucher

object PointRedeemer {
    const val VND_PER_POINT = 100L

    /** Số điểm được dùng: trả tối đa 50% đơn hàng, làm tròn xuống bội số của 10. */
    fun usablePoints(balance: Long, orderTotal: Long): Long {
        if (balance <= 0L || orderTotal <= 0L) return 0L
        return minOf(balance, orderTotal / 2 / VND_PER_POINT)
    }
}
