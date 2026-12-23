package com.app.training.domain.model

data class UserProgress(
    val totalXp: Int = 0,
    val level: Int = calculateLevel(totalXp)
) {
    val currentLevelStartXp: Int get() = getXpForLevel(level)
    val nextLevelXp: Int get() = getXpForLevel(level + 1)
    val xpInCurrentLevel: Int get() = (totalXp - currentLevelStartXp).coerceAtLeast(0)
    val xpNeededForCurrentLevelSpan: Int get() = (nextLevelXp - currentLevelStartXp).coerceAtLeast(1)
    val progressPercentage: Float
        get() = (xpInCurrentLevel.toFloat() / xpNeededForCurrentLevelSpan.toFloat()).coerceIn(0f, 1f)

    companion object {
        private val LEVEL_THRESHOLDS = intArrayOf(
            0,
            1000,
            2500,
            5000,
            9000,
            14000,
            20000,
            27000,
            35000,
            45000
        )

        fun getXpForLevel(level: Int): Int {
            if (level <= 1) return 0
            if (level <= LEVEL_THRESHOLDS.size) {
                return LEVEL_THRESHOLDS[level - 1]
            }
            val maxBase = LEVEL_THRESHOLDS.last()
            val extraLevels = level - LEVEL_THRESHOLDS.size
            return maxBase + extraLevels * 12000
        }

        fun calculateLevel(totalXp: Int): Int {
            val xp = totalXp.coerceAtLeast(0)
            for (i in LEVEL_THRESHOLDS.indices.reversed()) {
                if (xp >= LEVEL_THRESHOLDS[i]) {
                    return i + 1
                }
            }
            val extraXp = xp - LEVEL_THRESHOLDS.last()
            return LEVEL_THRESHOLDS.size + (extraXp / 12000)
        }
    }
}
