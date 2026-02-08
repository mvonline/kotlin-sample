package com.example.kutlin

import io.grpc.Server
import io.grpc.ServerBuilder
import org.springframework.context.SmartLifecycle
import org.springframework.stereotype.Component
import java.util.concurrent.atomic.AtomicBoolean

@Component
class GrpcServerLifecycle(
    private val greeterService: GreeterService,
) : SmartLifecycle {

    private val running = AtomicBoolean(false)
    private var server: Server? = null

    override fun start() {
        if (running.compareAndSet(false, true)) {
            server = ServerBuilder
                .forPort(9090)
                .addService(greeterService)
                .build()
                .start()
        }
    }

    override fun stop() {
        if (running.compareAndSet(true, false)) {
            server?.shutdown()
            server = null
        }
    }

    override fun isRunning(): Boolean = running.get()

    override fun getPhase(): Int = Integer.MAX_VALUE
}
