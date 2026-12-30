package com.demo.voucher

data class CartItem(val name: String, val unitPrice: Long, val quantity: Int)

object Cart {
    /** Tổng tiền hàng. Dòng có giá hoặc số lượng không dương bị bỏ qua. */
    fun subtotal(items: List<CartItem>): Long =
        items.filter { it.unitPrice > 0 && it.quantity > 0 }.sumOf { it.unitPrice }
}
