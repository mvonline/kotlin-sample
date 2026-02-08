package com.example.kutlin

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class RestHelloController {
    @GetMapping("/rest/hello")
    fun hello(): Map<String, String> = mapOf("message" to "Hello from REST")
}
