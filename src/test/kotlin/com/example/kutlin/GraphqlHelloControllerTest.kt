package com.example.kutlin

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.graphql.tester.AutoConfigureGraphQlTester
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.graphql.test.tester.GraphQlTester

@SpringBootTest
@AutoConfigureGraphQlTester
class GraphqlHelloControllerTest {

    @Autowired
    private lateinit var graphQlTester: GraphQlTester

    @Test
    fun `query hello returns message`() {
        graphQlTester.document("{ hello }")
            .execute()
            .path("hello")
            .entity(String::class.java)
            .satisfies { value ->
                assertThat(value).isEqualTo("Hello from GraphQL")
            }
    }
}
