package com.demo.voucher

data class Voucher(val code: String, val percent: Int, val maxDiscount: Long, val minOrder: Long)

object VoucherCatalog {
    private val vouchers = listOf(
        Voucher("SALE10", percent = 10, maxDiscount = 20_000L, minOrder = 0L),
        Voucher("SALE20", percent = 20, maxDiscount = 50_000L, minOrder = 200_000L),
    )

    /** Tìm voucher theo mã, không phân biệt hoa thường. */
    fun find(code: String): Voucher? = vouchers.firstOrNull { it.code == code }

    fun discountFor(subtotal: Long, voucher: Voucher): Long {
        if (subtotal <= voucher.minOrder) return 0L
        return minOf(subtotal * voucher.percent / 100, voucher.maxDiscount)
    }
}
