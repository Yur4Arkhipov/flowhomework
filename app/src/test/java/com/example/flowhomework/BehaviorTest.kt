package com.example.flowhomework

import io.kotest.core.spec.style.BehaviorSpec
import io.kotest.matchers.shouldBe
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import kotlinx.coroutines.flow.first

import com.example.flowhomework.data.Repository
import com.example.flowhomework.data.SourceThirst

class BehaviorTest : BehaviorSpec({

    given("Repository.getCombinedData") {
        `when`("collect данные с трех источников") {
            then("возвращаем 9 элементов отсортированные по убыванию") {
                runBlocking {
                    withTimeout(7000) {
                        val items = Repository().getCombinedData().first()
                        items.size shouldBe 9
                        items.first().title shouldBe "Данные три"
                        items.last().title shouldBe "Данные два"
                    }
                }
            }
        }
    }

    given("SourceThirst") {
        `when`("получаем поток данных") {
            then("эмитим 3 элемента с 'from 1 source'") {
                runBlocking {
                    withTimeout(4000) {
                        val items = SourceThirst().getData().first()
                        items.size shouldBe 3
                        items.all { it.source.contains("from 1 source") } shouldBe true
                    }
                }
            }
        }
    }
})