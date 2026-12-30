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
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import java.text.NumberFormat
import java.util.Locale

private const val SAMPLE_ORDER_TOTAL = 500_000L

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    ShippingFormScreen()
                }
            }
        }
    }
}

@Composable
fun VoucherScreen() {
    var voucherCode by rememberSaveable { mutableStateOf("") }
    var discount by rememberSaveable { mutableLongStateOf(0L) }
    var showError by rememberSaveable { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .safeDrawingPadding()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("Đơn hàng mẫu: ${formatVnd(SAMPLE_ORDER_TOTAL)}")
        OutlinedTextField(
            value = voucherCode,
            onValueChange = {
                voucherCode = it
                // Mã đã đổi thì kết quả và lỗi cũ không còn đúng.
                discount = 0L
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
                showError = !VoucherCalculator.isValidCode(voucherCode)
                discount = VoucherCalculator.calculateDiscount(SAMPLE_ORDER_TOTAL, voucherCode)
            },
            modifier = Modifier.testTag("applyButton"),
        ) {
            Text("Áp dụng")
        }
        Text(
            text = "Số tiền được giảm: ${formatVnd(discount)}",
            modifier = Modifier.testTag("discountText"),
        )
    }
}

private fun formatVnd(amount: Long): String =
    "${NumberFormat.getIntegerInstance(Locale.US).format(amount)} VNĐ"
