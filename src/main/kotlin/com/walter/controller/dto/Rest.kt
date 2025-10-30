package com.walter.controller.dto

import java.time.LocalDateTime

data class Rest<T>(
    val timeStamp: LocalDateTime,
    val data: T
) {
    companion object {
        fun <T> ok(data: T): Rest<T> {
            return Rest(LocalDateTime.now(), data)
        }
    }
}
