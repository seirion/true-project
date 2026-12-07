package com.trueedu.project.ui.spac

import com.trueedu.project.ui.views.schedule.RecentStockCodes
import org.junit.Assert.assertEquals
import org.junit.Test

class RecentStockCodesTest {

    @Test
    fun `add - 최근 항목이 맨 앞에 온다`() {
        assertEquals(listOf("b", "a"), RecentStockCodes.add(listOf("a"), "b"))
    }

    @Test
    fun `add - 이미 있는 종목은 중복 없이 맨 앞으로 이동`() {
        assertEquals(listOf("c", "a", "b"), RecentStockCodes.add(listOf("a", "b", "c"), "c"))
    }

    @Test
    fun `add - 5개를 넘으면 가장 오래된 항목을 버린다`() {
        val list = listOf("1", "2", "3", "4", "5")
        assertEquals(listOf("6", "1", "2", "3", "4"), RecentStockCodes.add(list, "6"))
    }

    @Test
    fun `remove - 해당 종목만 삭제`() {
        assertEquals(listOf("a", "c"), RecentStockCodes.remove(listOf("a", "b", "c"), "b"))
        assertEquals(listOf("a"), RecentStockCodes.remove(listOf("a"), "x"))
    }
}
