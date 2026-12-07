package com.trueedu.project.ui.views.schedule

/**
 * 예약 매매 추가 화면의 최근 검색 종목. 가장 최근 항목이 맨 앞.
 */
object RecentStockCodes {
    const val MAX_SIZE = 5

    fun add(list: List<String>, code: String): List<String> {
        return (listOf(code) + list.filter { it != code }).take(MAX_SIZE)
    }

    fun remove(list: List<String>, code: String): List<String> {
        return list.filter { it != code }
    }
}
