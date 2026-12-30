package com.demo.voucher

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class OrderHistoryTest {
    private fun order(id: Int, status: OrderStatus, total: Long = 100_000L) = Order(id, total, id * 1_000L, status)
    private val orders = listOf(order(1, OrderStatus.DELIVERED), order(2, OrderStatus.PENDING), order(3, OrderStatus.CANCELLED))

    @Test
    fun filter_byStatus() =
        assertEquals(listOf(2), OrderHistory.visible(orders, OrderStatus.PENDING).map { it.id })

    @Test
    fun filter_nullReturnsAll() = assertEquals(3, OrderHistory.visible(orders, null).size)

    @Test
    fun sort_newestFirst() = assertEquals(listOf(3, 2, 1), OrderHistory.visible(orders, null).map { it.id })

    @Test
    fun cancel_pendingIsAllowed() = assertTrue(OrderHistory.canCancel(order(1, OrderStatus.PENDING)))

    @Test
    fun cancel_deliveredIsRejected() = assertFalse(OrderHistory.canCancel(order(1, OrderStatus.DELIVERED)))

    @Test
    fun cancel_changesOnlyTarget() = assertEquals(
        listOf(OrderStatus.DELIVERED, OrderStatus.CANCELLED, OrderStatus.CANCELLED),
        OrderHistory.cancel(orders, 2).map { it.status },
    )

    @Test
    fun spent_excludesCancelled() = assertEquals(200_000L, OrderHistory.totalSpent(orders))

    @Test
    fun spent_emptyIsZero() = assertEquals(0L, OrderHistory.totalSpent(emptyList()))
}
