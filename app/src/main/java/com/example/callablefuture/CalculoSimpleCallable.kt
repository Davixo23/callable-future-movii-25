package com.example.callablefuture

import java.util.concurrent.Callable

class CalculoSimpleCallable:Callable<Int> {
    override fun call(): Int {
        val num1 = 200
        val num2 = 350
        return num1 + num2
    }
}