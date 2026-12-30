package com.demo.voucher

object OrderHistory {
    /** Lọc theo trạng thái (null là tất cả), đơn mới nhất đứng đầu. */
    fun visible(orders: List<Order>, status: OrderStatus?): List<Order> =
        orders.filter { status == null || it.status == status }.sortedBy { it.createdAt }

    fun canCancel(order: Order): Boolean =
        order.status == OrderStatus.PENDING || order.status == OrderStatus.CONFIRMED

    fun cancel(orders: List<Order>, id: Int): List<Order> =
        orders.map { if (it.id == id && canCancel(it)) it.copy(status = OrderStatus.CANCELLED) else it }

    /** Tổng đã chi, không tính đơn đã huỷ. */
    fun totalSpent(orders: List<Order>): Long = orders.sumOf { it.total }
}
