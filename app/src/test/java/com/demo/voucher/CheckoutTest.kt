package com.demo.voucher

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Test

class CheckoutTest {
    private fun item(price: Long, qty: Int) = CartItem("x", price, qty)
    private val sale20 = Voucher("SALE20", 20, 50_000L, 200_000L)

    @Test
    fun subtotal_multipliesByQuantity() =
        assertEquals(500_000L, Cart.subtotal(listOf(item(150_000L, 2), item(200_000L, 1))))

    @Test
    fun subtotal_ignoresNonPositiveLines() =
        assertEquals(100_000L, Cart.subtotal(listOf(item(100_000L, 1), item(50_000L, 0), item(-1L, 3))))

    @Test
    fun find_isCaseInsensitive() = assertNotNull(VoucherCatalog.find("sale10"))

    @Test
    fun find_unknownCodeReturnsNull() = assertNull(VoucherCatalog.find("NOPE"))

    @Test
    fun discount_appliesAtMinimumOrder() =
        assertEquals(40_000L, VoucherCatalog.discountFor(200_000L, sale20))

    @Test
    fun discount_isCapped() = assertEquals(50_000L, VoucherCatalog.discountFor(1_000_000L, sale20))

    @Test
    fun shipping_isFreeAtThreshold() = assertEquals(0L, ShippingCalculator.fee(500_000L))

    @Test
    fun shipping_isChargedBelowThreshold() = assertEquals(30_000L, ShippingCalculator.fee(499_000L))

    @Test
    fun checkout_freeShippingUsesSubtotalBeforeDiscount() {
        val result = CheckoutCalculator.checkout(listOf(item(510_000L, 1)), "SALE10")
        assertEquals(0L, result.shipping)
        assertEquals(490_000L, result.total)
    }
}
