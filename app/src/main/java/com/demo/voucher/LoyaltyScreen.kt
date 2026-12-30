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
fun LoyaltyScreen() {
    val orderTotal = 1_000_000L
    val balance = 5_257L
    var redeem by rememberSaveable { mutableStateOf(false) }
    val used = if (redeem) PointRedeemer.usablePoints(balance, orderTotal) else 0L
    val payable = orderTotal - used * PointRedeemer.VND_PER_POINT
    Column(
        modifier = Modifier.safeDrawingPadding().verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("Hạng thành viên: ${Loyalty.tier(2_000_000L)}", modifier = Modifier.testTag("tierText"))
        Text("Số dư: $balance điểm")
        Text("Đơn hàng: $orderTotal VNĐ")
        Button(onClick = { redeem = !redeem }, modifier = Modifier.testTag("redeemButton")) {
            Text(if (redeem) "Bỏ dùng điểm" else "Dùng điểm")
        }
        Text("Điểm đã dùng: $used", modifier = Modifier.testTag("usedText"))
        Text("Cần thanh toán: $payable VNĐ", modifier = Modifier.testTag("payableText"))
        Text("Điểm nhận thêm: ${Loyalty.earnedPoints(payable, 2_000_000L)}")
    }
}
