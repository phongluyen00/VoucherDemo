package com.demo.voucher

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import java.text.NumberFormat
import java.util.Locale

private val SAMPLE_ITEMS = listOf(
    CartItem("Áo thun", unitPrice = 150_000L, quantity = 2),
    CartItem("Quần jean", unitPrice = 200_000L, quantity = 1),
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    VoucherScreen()
                }
            }
        }
    }
}

@Composable
fun VoucherScreen() {
    var voucherCode by rememberSaveable { mutableStateOf("") }
    var appliedCode by rememberSaveable { mutableStateOf<String?>(null) }
    var showError by rememberSaveable { mutableStateOf(false) }

    val result = CheckoutCalculator.checkout(SAMPLE_ITEMS, appliedCode)

    Column(
        modifier = Modifier
            .safeDrawingPadding()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        SAMPLE_ITEMS.forEach { item ->
            Text("${item.name} x${item.quantity}: ${formatVnd(item.unitPrice * item.quantity)}")
        }
        Text("Tạm tính: ${formatVnd(result.subtotal)}", modifier = Modifier.testTag("subtotalText"))
        OutlinedTextField(
            value = voucherCode,
            onValueChange = {
                voucherCode = it
                // Mã đã đổi thì kết quả và lỗi cũ không còn đúng.
                appliedCode = null
                showError = false
            },
            label = { Text("Mã giảm giá") },
            singleLine = true,
            isError = showError,
            supportingText = if (showError) {
                {
                    Text(
                        text = "Mã giảm giá không hợp lệ",
                        color = Color.Red,
                        modifier = Modifier.testTag("errorText"),
                    )
                }
            } else {
                null
            },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("voucherInput"),
        )
        Button(
            onClick = {
                showError = VoucherCatalog.find(voucherCode) == null
                appliedCode = voucherCode.takeUnless { showError }
            },
            modifier = Modifier.testTag("applyButton"),
        ) {
            Text("Áp dụng")
        }
        Text(
            text = "Số tiền được giảm: ${formatVnd(result.discount)}",
            modifier = Modifier.testTag("discountText"),
        )
        Text("Phí giao hàng: ${formatVnd(result.shipping)}", modifier = Modifier.testTag("shippingText"))
        Text(
            text = "Tổng thanh toán: ${formatVnd(result.total)}",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.testTag("totalText"),
        )
    }
}

private fun formatVnd(amount: Long): String =
    "${NumberFormat.getIntegerInstance(Locale.US).format(amount)} VNĐ"
