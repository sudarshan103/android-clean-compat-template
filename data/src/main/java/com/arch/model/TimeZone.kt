package com.arch.model

/**
 * TimeZone domain model representing timezone information from API.
 * Encapsulates all timezone related data returned from TimeZone API.
 */
data class TimeZone(
    val abbreviation: String,
    val datetime: String,
    val timezone: String,
    val utcOffset: String,
    val dayOfWeek: Int,
    val dayOfYear: Int,
    val weekNumber: Int,
    val unixTime: Long,
    val isDst: Boolean,
    val dstOffset: Int,
    val rawOffset: Int,
    val clientIp: String?,
    val dstFrom: String?,
    val dstUntil: String?,
    val utcDatetime: String?
)
