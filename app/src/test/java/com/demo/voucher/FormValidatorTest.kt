package com.demo.voucher

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class FormValidatorTest {
    @Test
    fun name_valid() = assertTrue(FormValidator.isValidName("Nguyễn Văn An"))

    @Test
    fun name_blankIsRejected() = assertFalse(FormValidator.isValidName("    "))

    @Test
    fun phone_tenDigits() = assertTrue(FormValidator.isValidPhone("0912345678"))

    @Test
    fun phone_plus84IsAccepted() = assertTrue(FormValidator.isValidPhone("+84912345678"))

    @Test
    fun phone_tooShort() = assertFalse(FormValidator.isValidPhone("09123"))

    @Test
    fun address_tooShort() = assertFalse(FormValidator.isValidAddress("Hà Nội"))

    @Test
    fun note_exactly200IsAccepted() = assertTrue(FormValidator.isValidNote("a".repeat(200)))

    @Test
    fun note_201IsRejected() = assertFalse(FormValidator.isValidNote("a".repeat(201)))

    @Test
    fun form_allValidHasNoError() = assertEquals(
        emptyList<String>(),
        FormValidator.errors(ShippingForm("An", "0912345678", "12 Lê Lợi, Quận 1")),
    )
}
