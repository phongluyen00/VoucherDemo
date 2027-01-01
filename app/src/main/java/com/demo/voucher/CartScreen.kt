package com.demo.voucher

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp

@Composable
fun CartScreen(lines: List<ShopLine>, onChange: (List<ShopLine>) -> Unit, onBack: () -> Unit) {
    Column(
        modifier = Modifier.safeDrawingPadding().verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        TextButton(onClick = onBack) { Text("Quay lại") }
        Text("Giỏ hàng", style = MaterialTheme.typography.headlineSmall)
        if (lines.isEmpty()) Text("Giỏ hàng trống")
        else Text("Có ${lines.size} loại sản phẩm", modifier = Modifier.testTag("cartKinds"))
        lines.forEach { line ->
            Text("${line.name}: ${line.price} VNĐ x ${line.quantity}")
            Row {
                TextButton(onClick = { onChange(ShopCart.changeQuantity(lines, line.id, -1)) }) { Text("Giảm") }
                TextButton(onClick = { onChange(ShopCart.changeQuantity(lines, line.id, 1)) }) { Text("Tăng") }
                TextButton(onClick = { onChange(ShopCart.remove(lines, line.id)) }) { Text("Xoá") }
            }
        }
        Text("Tổng: ${ShopCart.total(lines)} VNĐ", modifier = Modifier.testTag("cartTotal"))
    }
}
