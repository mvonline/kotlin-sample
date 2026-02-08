package com.example.kutlin

import com.example.kutlin.grpc.GreeterGrpcKt
import com.example.kutlin.grpc.HelloRequest
import io.grpc.ManagedChannelBuilder
import kotlinx.coroutines.runBlocking
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.springframework.boot.test.context.SpringBootTest
import java.time.Duration

@SpringBootTest
class GrpcGreeterServiceTest {

    @Test
    fun `grpc sayHello returns greeting`() = runBlocking {
        val deadline = System.nanoTime() + Duration.ofSeconds(2).toNanos()
        var lastError: Throwable? = null

        while (System.nanoTime() < deadline) {
            try {
                ManagedChannelBuilder.forAddress("localhost", 9090)
                    .usePlaintext()
                    .build()
                    .use { channel ->
                        val stub = GreeterGrpcKt.GreeterCoroutineStub(channel)
                        val response = stub.sayHello(
                            HelloRequest.newBuilder().setName("World").build()
                        )
                        assertThat(response.message).isEqualTo("Hello, World from gRPC")
                        return@runBlocking
                    }
            } catch (t: Throwable) {
                lastError = t
                Thread.sleep(100)
            }
        }

        throw AssertionError("gRPC server did not respond in time", lastError)
    }
}
