package com.example.flowhomework.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine

class Repository {
    private val sourceThirst = SourceThirst()
    private val sourceSecond = SourceSecond()
    private val sourceThird = SourceThird()

    fun getCombinedData(): Flow<List<Item>> {
        return combine(
            sourceThirst.getData(),
            sourceSecond.getData(),
            sourceThird.getData()
        ) { source1, source2, source3 ->
            (source1 + source2 + source3).sortedByDescending { it.title }
        }
    }
}