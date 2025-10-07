package com.example.aaaaaevaluable1

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.aaaaaevaluable1.databinding.ActivityMainBinding


class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.boton.setOnClickListener {
            rollDice()
        }
    }

    private fun rollDice() {
        val dice = Dice(6)
        val diceRoll = dice.diceRoll()
        val dR = when(diceRoll) {
            1 -> R.drawable.perspective_dice_six_faces_one
            2 -> R.drawable.perspective_dice_six_faces_two
            3 -> R.drawable.perspective_dice_six_faces_three
            4 -> R.drawable.perspective_dice_six_faces_four
            5 -> R.drawable.perspective_dice_six_faces_five
            6 -> R.drawable.dice_six
            else -> R.drawable.dice_six
        }
        binding.imagen.setImageResource(dR)
    }
}


class Dice(private val numSides: Int) {
    fun diceRoll(): Int {
        return (1..numSides).random()
    }
}
