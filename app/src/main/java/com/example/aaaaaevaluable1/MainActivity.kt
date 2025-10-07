package com.example.aaaaaevaluable1

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.butterOne.setOnClickListener {
            rollDice()
        }

    }

    private fun rollDice(){
        val dice = Dice(6)
        val sides = dice.diceRoll()
        val dR = when(sides){
            1-> R.drawable.perspective_dice_six_faces_one
            2-> R.drawable.perspective_dice_six_faces_two
            3-> R.drawable.perspective_dice_six_faces_three
            4-> R.drawable.perspective_dice_six_faces_four
            5-> R.drawable.perspective_dice_six_faces_five
            1-> R.drawable.perspective_dice_six_faces_

        }
    }


}

class Dice(private val numSides : Int) {


    fun diceRoll(): Int {
        return (1..numSides).random()
    }
}
