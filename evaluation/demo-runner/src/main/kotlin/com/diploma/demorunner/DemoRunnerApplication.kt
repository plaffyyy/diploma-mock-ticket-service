package com.diploma.demorunner

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class DemoRunnerApplication

fun main(args: Array<String>) {
	runApplication<DemoRunnerApplication>(*args)
}
