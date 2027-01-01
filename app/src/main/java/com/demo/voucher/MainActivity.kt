package com.demo.voucher

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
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
                    ShopApp()
                }
            }
        }
    }
}

private enum class Page { HOME, CART, PROFILE }

@Composable
fun ShopApp() {
    var email by rememberSaveable { mutableStateOf("") }
    var page by rememberSaveable { mutableStateOf(Page.HOME) }
    // Giỏ mẫu; chỉ giữ số lượng để khôi phục được khi xoay màn hình.
    var quantities by rememberSaveable { mutableStateOf(intArrayOf(1, 2)) }
    val lines = SAMPLE_LINES.mapIndexed { index, line -> line.copy(quantity = quantities.getOrElse(index) { 0 }) }
        .filter { quantities.getOrElse(it.id - 1) { 0 } >= 0 }

    BackHandler(enabled = email.isNotEmpty() && page != Page.HOME) { page = Page.HOME }
    when {
        email.isEmpty() -> LoginScreen(onLoggedIn = { email = it; page = Page.HOME })
        page == Page.CART -> CartScreen(
            lines = lines,
            onChange = { updated ->
                quantities = IntArray(SAMPLE_LINES.size) { index ->
                    updated.firstOrNull { it.id == index + 1 }?.quantity ?: -1
                }
            },
            onBack = { page = Page.HOME },
        )
        page == Page.PROFILE -> ProfileScreen(onBack = { page = Page.HOME })
        else -> HomeScreen(
            email = email,
            cartCount = lines.sumOf { it.quantity },
            onCart = { page = Page.CART },
            onProfile = { page = Page.PROFILE },
            onLogout = { email = "" },
        )
    }
}

private val SAMPLE_LINES = listOf(
    ShopLine(1, "Áo thun", 150_000L, 1),
    ShopLine(2, "Tất", 30_000L, 2),
)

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
