package com.demo.voucher

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ProfileRulesTest {
    @Test
    fun name_blankIsRejected() {
        assertFalse(ProfileRules.isValidName("    "))
    }

    @Test
    fun name_limitIsForty() {
        assertTrue(ProfileRules.isValidName("a".repeat(40)))
        assertFalse(ProfileRules.isValidName("a".repeat(41)))
    }

    @Test
    fun year_thirteenIsAccepted() {
        assertTrue(ProfileRules.isValidBirthYear("2013", 2026))
    }

    @Test
    fun year_blankIsRejected() {
        assertFalse(ProfileRules.isValidBirthYear("", 2026))
    }
}
