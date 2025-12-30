package com.example.flowhomework.data

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class SourceThirst {
    fun getData(): Flow<List<Item>> = flow {
        delay(3000)
        val items = listOf(
            Item("1", "Данные один", "from 1 source"),
            Item("2", "Данные два", "from 1 source"),
            Item("3", "Данные три", "from 1 source")
        )
        emit(items)
    }
}

class SourceSecond {
    fun getData(): Flow<List<Item>> = flow {
        delay(5000)
        val items = listOf(
            Item("1", "Данные один", "from 2 source"),
            Item("2", "Данные два", "from 2 source"),
            Item("3", "Данные три", "from 2 source")
        )
        emit(items)
    }
}

class SourceThird {
    fun getData(): Flow<List<Item>> = flow {
        delay(4000)
        val items = listOf(
            Item("1", "Данные один", "from 3 source"),
            Item("2", "Данные два", "from 3 source"),
            Item("3", "Данные три", "from 3 source")
        )
        emit(items)
    }
}