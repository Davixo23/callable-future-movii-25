package com.example.callablefuture

import java.util.concurrent.Callable

class CalculoComplejoCallable: Callable<String> {
    override fun call(): String {
        Thread.sleep(10000)
        return "Tarea de larga duración completada con exito!!!!"
    }
}