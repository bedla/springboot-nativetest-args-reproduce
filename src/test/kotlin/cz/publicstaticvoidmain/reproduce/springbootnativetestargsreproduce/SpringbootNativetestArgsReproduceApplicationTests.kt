@file:OptIn(ExperimentalUuidApi::class)

package cz.publicstaticvoidmain.reproduce.springbootnativetestargsreproduce

import org.junit.jupiter.api.Test
import org.springframework.boot.runApplication
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

class SpringbootNativetestArgsReproduceApplicationTests {
    @Test
    fun myTest() {
        runApplication<SpringbootNativetestArgsReproduceApplication>("--foo=${randomValueNotSuitableForAnnotationValue()}")
    }

    companion object {
        fun randomValueNotSuitableForAnnotationValue() = Uuid.random().toString()
    }
}
