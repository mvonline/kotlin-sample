package com.example.kutlin

import com.example.kutlin.grpc.GreeterGrpcKt
import com.example.kutlin.grpc.HelloReply
import com.example.kutlin.grpc.HelloRequest
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.springframework.stereotype.Service

@Service
class GreeterService : GreeterGrpcKt.GreeterCoroutineImplBase() {
    override suspend fun sayHello(request: HelloRequest): HelloReply = withContext(Dispatchers.IO) {
        HelloReply.newBuilder()
            .setMessage("Hello, ${request.name} from gRPC")
            .build()
    }
}
