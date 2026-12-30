package com.demo.voucher

data class Checkout(val subtotal: Long, val discount: Long, val shipping: Long, val total: Long)

object CheckoutCalculator {
    fun checkout(items: List<CartItem>, code: String?): Checkout {
        val subtotal = Cart.subtotal(items)
        val voucher = code?.let { VoucherCatalog.find(it) }
        val discount = voucher?.let { VoucherCatalog.discountFor(subtotal, it) } ?: 0L
        val shipping = ShippingCalculator.fee(subtotal - discount)
        return Checkout(subtotal, discount, shipping, subtotal - discount + shipping)
    }
}
