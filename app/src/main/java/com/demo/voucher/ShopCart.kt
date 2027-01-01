package com.demo.voucher

data class ShopLine(val id: Int, val name: String, val price: Long, val quantity: Int)

object ShopCart {
    const val MAX_QUANTITY = 10

    /** Đổi số lượng, luôn trong khoảng 1 đến 10. */
    fun changeQuantity(lines: List<ShopLine>, id: Int, delta: Int): List<ShopLine> =
        lines.map { if (it.id == id) it.copy(quantity = (it.quantity + delta).coerceIn(1, MAX_QUANTITY)) else it }

    fun remove(lines: List<ShopLine>, id: Int): List<ShopLine> = lines.filterNot { it.id == id }

    fun total(lines: List<ShopLine>): Long = lines.sumOf { it.price * it.quantity }
}
