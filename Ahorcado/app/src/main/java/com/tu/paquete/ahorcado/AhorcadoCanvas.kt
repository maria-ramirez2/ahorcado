package com.tu.paquete.ahorcado //
import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import android.view.View

class AhorcadoCanvas @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null, defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private var errores = 0

    private val pincelPoste = Paint().apply {
        color = Color.DKGRAY
        strokeWidth = 12f
        style = Paint.Style.STROKE
    }

    private val pincelCuerpo = Paint().apply {
        color = Color.BLACK
        strokeWidth = 8f
        style = Paint.Style.STROKE
    }

    fun setErrores(numErrores: Int) {
        this.errores = numErrores
        invalidate() // Obliga al canvas a redibujarse inmediatamente
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        // 1. Dibujamos la horca o poste base (Siempre visible)
        canvas.drawLine(50f, 280f, 200f, 280f, pincelPoste) // Base
        canvas.drawLine(100f, 280f, 100f, 50f, pincelPoste)  // Poste vertical
        canvas.drawLine(100f, 50f, 220f, 50f, pincelPoste)   // Poste horizontal
        canvas.drawLine(220f, 50f, 220f, 90f, pincelPoste)   // Cuerda

        // 2. Dibujo de partes del cuerpo condicionado por la cantidad de errores
        if (errores >= 1) { // Cabeza
            canvas.drawCircle(220f, 115f, 25f, pincelCuerpo)
        }
        if (errores >= 2) { // Tronco o Cuerpo
            canvas.drawLine(220f, 140f, 220f, 210f, pincelCuerpo)
        }
        if (errores >= 3) { // Brazo izquierdo
            canvas.drawLine(220f, 160f, 190f, 180f, pincelCuerpo)
        }
        if (errores >= 4) { // Brazo derecho
            canvas.drawLine(220f, 160f, 250f, 180f, pincelCuerpo)
        }
        if (errores >= 5) { // Pierna izquierda
            canvas.drawLine(220f, 210f, 190f, 250f, pincelCuerpo)
        }
        if (errores >= 6) { // Pierna derecha
            canvas.drawLine(220f, 210f, 250f, 250f, pincelCuerpo)
        }
    }
}