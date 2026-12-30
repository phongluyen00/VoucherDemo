package com.demo.voucher

enum class Tier(val earnPercent: Int) { MEMBER(100), SILVER(120), GOLD(150) }

object Loyalty {
    private const val SILVER_FROM = 2_000_000L
    private const val GOLD_FROM = 5_000_000L
    private const val VND_PER_EARNED_POINT = 10_000L

    /** Hạng theo tổng chi tiêu: từ 2 triệu là SILVER, từ 5 triệu là GOLD. */
    fun tier(totalSpent: Long): Tier = when {
        totalSpent > GOLD_FROM -> Tier.GOLD
        totalSpent > SILVER_FROM -> Tier.SILVER
        else -> Tier.MEMBER
    }

    /** Điểm nhận được: 1 điểm mỗi 10.000, nhân hệ số hạng. */
    fun earnedPoints(orderTotal: Long, totalSpent: Long): Long {
        if (orderTotal <= 0L) return 0L
        return orderTotal / VND_PER_EARNED_POINT * tier(totalSpent).earnPercent / 100
    }
}
