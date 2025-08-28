package com.example.callablefuture

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors
import java.util.concurrent.Future

class MainActivity : AppCompatActivity() {
    private lateinit var tvTareaLarga : TextView
    private lateinit var tvTareaCorta: TextView
    private lateinit var btTareaLarga: Button
    private lateinit var btTareaCorta: Button

    // Executor Service
    private val executor: ExecutorService = Executors.newSingleThreadExecutor()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // cargar componentes visuales
        tvTareaLarga = findViewById(R.id.tvTareaLarga)
        tvTareaCorta = findViewById(R.id.tvTareaCorta)
        btTareaLarga = findViewById(R.id.btTareaLarga)
        btTareaCorta = findViewById(R.id.btTareaCorta)

        btTareaLarga.setOnClickListener {
            val future: Future<String> = executor.submit(
                CalculoComplejoCallable())
            Thread{
                try {
                    val result = future.get()
                    runOnUiThread {
                        tvTareaLarga.text = "Resultado de la tarea larga: $result"
                    }
                }catch (e:Exception)
                {
                    e.printStackTrace()
                }
            }.start()
        }
        btTareaCorta.setOnClickListener {
            val future: Future<Int> = executor.submit(
                CalculoSimpleCallable())
            Thread{
                try {
                    val result = future.get()
                    runOnUiThread {
                        tvTareaCorta.text = "Resultado de la tarea corta: $result"
                    }
                }catch (e:Exception)
                {
                    e.printStackTrace()
                }
            }.start()
        }


    }

    override fun onDestroy() {
        super.onDestroy()
        executor.shutdown()
    }

}