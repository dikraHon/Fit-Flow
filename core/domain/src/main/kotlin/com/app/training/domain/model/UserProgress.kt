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
            0,      // Level 1: 0 XP
            1000,   // Level 2: 1000 XP
            2500,   // Level 3: 2500 XP
            5000,   // Level 4: 5000 XP
            9000,   // Level 5: 9000 XP
            14000,  // Level 6: 14000 XP
            20000,  // Level 7: 20000 XP
            27000,  // Level 8: 27000 XP
            35000,  // Level 9: 35000 XP
            45000   // Level 10: 45000 XP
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
