package com.demo.voucher

import org.junit.Assert.assertEquals
import org.junit.Test

class LoyaltyTest {
    @Test
    fun earn_member() = assertEquals(25L, Loyalty.earnedPoints(250_000L, 0L))

    @Test
    fun earn_goldMultiplier() = assertEquals(150L, Loyalty.earnedPoints(1_000_000L, 6_000_000L))

    @Test
    fun earn_negativeOrderGivesNothing() = assertEquals(0L, Loyalty.earnedPoints(-1L, 0L))

    @Test
    fun tier_silverAtThreshold() = assertEquals(Tier.SILVER, Loyalty.tier(2_000_000L))

    @Test
    fun tier_goldAboveThreshold() = assertEquals(Tier.GOLD, Loyalty.tier(6_000_000L))

    @Test
    fun redeem_cappedAtHalfOfOrder() = assertEquals(1_000L, PointRedeemer.usablePoints(5_000L, 200_000L))

    @Test
    fun redeem_roundsDownToTens() = assertEquals(50L, PointRedeemer.usablePoints(57L, 1_000_000L))

    @Test
    fun redeem_zeroBalance() = assertEquals(0L, PointRedeemer.usablePoints(0L, 1_000_000L))
}
