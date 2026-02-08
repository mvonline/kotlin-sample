package com.example.kutlin

import org.springframework.graphql.data.method.annotation.QueryMapping
import org.springframework.stereotype.Controller

@Controller
class GraphqlHelloController {
    @QueryMapping
    fun hello(): String = "Hello from GraphQL"
}
