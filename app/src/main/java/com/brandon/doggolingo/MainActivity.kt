package com.brandon.doggolingo

import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() {

    private var selectedGoalName: String = "Pawsome"
    private var selectedGoalDesc: String = "5 min / day"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val cardPawsome = findViewById<LinearLayout>(R.id.cardPawsome)
        val cardBark = findViewById<LinearLayout>(R.id.cardBark)
        val cardHowl = findViewById<LinearLayout>(R.id.cardHowl)
        val cardAlpha = findViewById<LinearLayout>(R.id.cardAlpha)

        val tvPawsomeDesc = findViewById<TextView>(R.id.tvPawsomeDesc)
        val tvBarkDesc = findViewById<TextView>(R.id.tvBarkDesc)
        val tvHowlDesc = findViewById<TextView>(R.id.tvHowlDesc)
        val tvAlphaDesc = findViewById<TextView>(R.id.tvAlphaDesc)

        val cards = listOf(cardPawsome, cardBark, cardHowl, cardAlpha)
        val descs = listOf(tvPawsomeDesc, tvBarkDesc, tvHowlDesc, tvAlphaDesc)
        val goalNames = listOf("Pawsome", "Bark", "Howl", "Alpha")
        val goalDescs = listOf("5 min / day", "10 min / day", "15 min / day", "20 min / day")

        fun selectCard(index: Int) {
            for (i in cards.indices) {
                if (i == index) {
                    cards[i].background = ContextCompat.getDrawable(this, R.drawable.bg_goal_card_selected)
                    descs[i].setTextColor(0xFF58CC02.toInt())
                    descs[i].setTypeface(null, android.graphics.Typeface.BOLD)
                } else {
                    cards[i].background = ContextCompat.getDrawable(this, R.drawable.bg_goal_card)
                    descs[i].setTextColor(0xFF777777.toInt())
                    descs[i].setTypeface(null, android.graphics.Typeface.NORMAL)
                }
            }
            selectedGoalName = goalNames[index]
            selectedGoalDesc = goalDescs[index]
        }

        cardPawsome.setOnClickListener { selectCard(0) }
        cardBark.setOnClickListener { selectCard(1) }
        cardHowl.setOnClickListener { selectCard(2) }
        cardAlpha.setOnClickListener { selectCard(3) }

        val btnContinue = findViewById<Button>(R.id.btnContinue)
        btnContinue.setOnClickListener {
            Toast.makeText(
                this,
                getString(R.string.goal_selected_toast, selectedGoalName, selectedGoalDesc),
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
