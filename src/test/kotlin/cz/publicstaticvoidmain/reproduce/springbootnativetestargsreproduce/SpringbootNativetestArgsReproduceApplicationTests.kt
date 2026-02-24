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
        // with static args values I can use @SpringBootTest, but not in this case
        fun randomValueNotSuitableForAnnotationValue() = Uuid.random().toString()
    }
}
