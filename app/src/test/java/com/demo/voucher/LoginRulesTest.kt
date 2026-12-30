package com.demo.voucher

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class LoginRulesTest {
    @Test
    fun email_validIsAccepted() {
        assertTrue(LoginRules.isValidEmail("  lan@demo.vn "))
    }

    @Test
    fun email_missingDomainIsRejected() {
        assertFalse(LoginRules.isValidEmail("lan@demo"))
    }

    @Test
    fun password_sevenCharsIsRejected() {
        assertFalse(LoginRules.isValidPassword("abc1234"))
    }

    @Test
    fun password_eightCharsIsAccepted() {
        assertTrue(LoginRules.isValidPassword("abcd1234"))
    }

    @Test
    fun lock_atFiveFails() {
        assertTrue(LoginRules.isLocked(5))
    }
}
