package com.demo.voucher

import org.junit.Assert.assertEquals
import org.junit.Test

class ShopCartTest {
    private val lines = listOf(ShopLine(1, "Áo", 150_000L, 1), ShopLine(2, "Tất", 30_000L, 2))

    @Test
    fun quantity_neverBelowOne() {
        assertEquals(1, ShopCart.changeQuantity(lines, 1, -1)[0].quantity)
    }

    @Test
    fun quantity_cappedAtTen() {
        assertEquals(10, ShopCart.changeQuantity(lines, 1, 20)[0].quantity)
    }

    @Test
    fun remove_onlyTarget() {
        assertEquals(listOf(2), ShopCart.remove(lines, 1).map { it.id })
    }

    @Test
    fun total_multipliesQuantity() {
        assertEquals(210_000L, ShopCart.total(lines))
    }
}
