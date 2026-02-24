package cz.publicstaticvoidmain.reproduce.springbootnativetestargsreproduce

import org.springframework.boot.ApplicationArguments
import org.springframework.boot.ApplicationRunner
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.stereotype.Component

@SpringBootApplication
class SpringbootNativetestArgsReproduceApplication

fun main(args: Array<String>) {
    runApplication<SpringbootNativetestArgsReproduceApplication>(*args)
}

@Component
class Starter : ApplicationRunner {
    override fun run(args: ApplicationArguments) {
        println("*** ${args.sourceArgs.contentToString()}")
    }
}