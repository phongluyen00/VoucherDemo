package com.demo.voucher

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp

@Composable
fun OrderHistoryScreen() {
    var orders by remember { mutableStateOf(SAMPLE_ORDERS) }
    var status by remember { mutableStateOf<OrderStatus?>(null) }
    Column(
        modifier = Modifier.safeDrawingPadding().verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("Tổng đã chi: ${OrderHistory.totalSpent(orders)} VNĐ", modifier = Modifier.testTag("spentText"))
        Row {
            TextButton(onClick = { status = null }) { Text("Tất cả") }
            TextButton(onClick = { status = OrderStatus.PENDING }) { Text("Chờ") }
            TextButton(onClick = { status = OrderStatus.CANCELLED }) { Text("Đã huỷ") }
        }
        OrderHistory.visible(orders, status).forEach { order ->
            Text("Đơn #${order.id}: ${order.total} VNĐ, ${order.status}")
            if (OrderHistory.canCancel(order)) {
                Button(
                    onClick = { orders = OrderHistory.cancel(orders, order.id) },
                    modifier = Modifier.testTag("cancel${order.id}"),
                ) {
                    Text("Huỷ đơn #${order.id}")
                }
            }
        }
    }
}

private val SAMPLE_ORDERS = listOf(
    Order(1, 150_000L, 1_000L, OrderStatus.DELIVERED),
    Order(2, 320_000L, 2_000L, OrderStatus.CONFIRMED),
    Order(3, 90_000L, 3_000L, OrderStatus.PENDING),
)
