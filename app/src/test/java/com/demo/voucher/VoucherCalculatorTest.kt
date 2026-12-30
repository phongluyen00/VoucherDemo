package com.demo.voucher

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class VoucherCalculatorTest {

    private fun discount(total: Long, code: String?) =
        VoucherCalculator.calculateDiscount(total, code)

    @Test
    fun order100k_returnsTenPercent() {
        assertEquals(10_000L, discount(100_000L, "SALE10"))
    }

    @Test
    fun orderJustBelowBoundary_isNotCapped() {
        assertEquals(19_999L, discount(199_990L, "SALE10"))
    }

    @Test
    fun order200k_returnsExactlyCap() {
        assertEquals(20_000L, discount(200_000L, "SALE10"))
    }

    @Test
    fun orderJustAboveBoundary_isCapped() {
        assertEquals(20_000L, discount(200_010L, "SALE10"))
    }

    @Test
    fun order500k_isCappedAt20k() {
        assertEquals(20_000L, discount(500_000L, "SALE10"))
    }

    @Test
    fun maxLongOrder_isCappedWithoutOverflow() {
        assertEquals(20_000L, discount(Long.MAX_VALUE, "SALE10"))
    }

    @Test
    fun emptyOrNullCode_returnsZero() {
        for (code in listOf("", null)) {
            assertFalse("code=$code", VoucherCalculator.isValidCode(code))
            assertEquals("code=$code", 0L, discount(500_000L, code))
        }
    }

    @Test
    fun malformedCode_returnsZero() {
        for (code in listOf("   ", "SALE@10", "SALE 10", " SALE10", "SALE10\n", "GIẢM10")) {
            assertFalse("code='$code'", VoucherCalculator.isValidCode(code))
            assertEquals("code='$code'", 0L, discount(500_000L, code))
        }
    }

    @Test
    fun lettersOnlyDigitsOnlyAndLowercaseCodes_areValid() {
        for (code in listOf("SALE", "2026", "sale10", "A")) {
            assertTrue("code=$code", VoucherCalculator.isValidCode(code))
            assertEquals("code=$code", 10_000L, discount(100_000L, code))
        }
    }

    @Test
    fun zeroOrder_returnsZero() {
        assertEquals(0L, discount(0L, "SALE10"))
    }

    @Test
    fun negativeOrder_returnsZero() {
        assertEquals(0L, discount(-100_000L, "SALE10"))
        assertEquals(0L, discount(Long.MIN_VALUE, "SALE10"))
    }
}
