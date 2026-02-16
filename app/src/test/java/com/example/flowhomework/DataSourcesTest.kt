package com.example.flowhomework

import com.example.flowhomework.data.SourceSecond
import com.example.flowhomework.data.SourceThird
import com.example.flowhomework.data.SourceThirst
import io.kotest.core.spec.style.FeatureSpec
import io.kotest.matchers.collections.shouldHaveSize
import io.kotest.matchers.shouldBe
import kotlinx.coroutines.flow.first

class DataSourcesTest : FeatureSpec({

    feature("SourceFirst") {
        scenario("Должно возвращаться 3 элемента") {
            val source = SourceThirst()
            val data = source.getData().first()

            data shouldHaveSize 3
        }
        scenario("Все элементы должны быть из SourceThirst") {
            val source = SourceThirst()
            val data = source.getData().first()

            data.all { it.source == "from 1 source" } shouldBe true
        }
    }

    feature("SourceSecond") {
        scenario("Должно возвращаться 3 элемента") {
            val source = SourceSecond()
            val data = source.getData().first()

            data shouldHaveSize 3
        }
        scenario("Все элементы должны быть из SourceSecond") {
            val source = SourceSecond()
            val data = source.getData().first()

            data.all { it.source == "from 2 source" } shouldBe true
        }
    }

    feature("SourceThird") {
        scenario("Должно возвращаться 3 элемента") {
            val source = SourceThird()
            val data = source.getData().first()

            data shouldHaveSize 3
        }
        scenario("Все элементы должны быть из SourceThird") {
            val source = SourceThird()
            val data = source.getData().first()

            data.all { it.source == "from 3 source" } shouldBe true
        }
    }
})