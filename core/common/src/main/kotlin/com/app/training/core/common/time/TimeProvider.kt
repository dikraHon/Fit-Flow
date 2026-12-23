package com.app.training.core.common.time

import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId

interface TimeProvider {
    fun currentTimeMillis(): Long
    fun zoneId(): ZoneId
    fun today(): LocalDate = Instant.ofEpochMilli(currentTimeMillis()).atZone(zoneId()).toLocalDate()
    fun toLocalDate(epochMillis: Long): LocalDate =
        Instant.ofEpochMilli(epochMillis).atZone(zoneId()).toLocalDate()
}

class SystemTimeProvider : TimeProvider {
    override fun currentTimeMillis(): Long = System.currentTimeMillis()
    override fun zoneId(): ZoneId = ZoneId.systemDefault()
}
