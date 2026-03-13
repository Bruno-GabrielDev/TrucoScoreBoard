package br.edu.ifsp.scl.sc3044122.TrucoScoreBoard


import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var scoreA = 0
    private var scoreB = 0
    private val maxScore = 12
    private val maoDeOnze = 11

    private lateinit var tvScoreA: TextView
    private lateinit var tvScoreB: TextView
    private lateinit var tvStatusA: TextView
    private lateinit var tvStatusB: TextView
    private lateinit var tvInfo: TextView

    private lateinit var btnAdd1A: Button
    private lateinit var btnAdd3A: Button
    private lateinit var btnAdd1B: Button
    private lateinit var btnAdd3B: Button
    private lateinit var btnRestart: Button

    private var gameOver = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvScoreA   = findViewById(R.id.tvScoreA)
        tvScoreB   = findViewById(R.id.tvScoreB)
        tvStatusA  = findViewById(R.id.tvStatusA)
        tvStatusB  = findViewById(R.id.tvStatusB)
        tvInfo     = findViewById(R.id.tvInfo)

        btnAdd1A   = findViewById(R.id.btnAdd1A)
        btnAdd3A   = findViewById(R.id.btnAdd3A)
        btnAdd1B   = findViewById(R.id.btnAdd1B)
        btnAdd3B   = findViewById(R.id.btnAdd3B)
        btnRestart = findViewById(R.id.btnRestart)

        btnAdd1A.setOnClickListener { addPoints("A", 1) }
        btnAdd3A.setOnClickListener { addPoints("A", 3) }
        btnAdd1B.setOnClickListener { addPoints("B", 1) }
        btnAdd3B.setOnClickListener { addPoints("B", 3) }
        btnRestart.setOnClickListener { restartGame() }

        updateUI()
    }

    private fun addPoints(team: String, points: Int) {
        if (gameOver) return

        if (team == "A") {
            scoreA = minOf(scoreA + points, maxScore)
        } else {
            scoreB = minOf(scoreB + points, maxScore)
        }

        updateUI()
        checkGameState()
    }

    private fun checkGameState() {
        if (scoreA >= maxScore) {
            endGame("Equipe A")
            return
        }
        if (scoreB >= maxScore) {
            endGame("Equipe B")
            return
        }

        val aOnze = scoreA == maoDeOnze
        val bOnze = scoreB == maoDeOnze

        tvStatusA.visibility = if (aOnze) View.VISIBLE else View.GONE
        tvStatusB.visibility = if (bOnze) View.VISIBLE else View.GONE

        when {
            aOnze && bOnze -> tvInfo.text = "⚠️ Ambas as equipes na mão de 11!"
            aOnze -> tvInfo.text = "⚠️ Equipe A está na mão de 11!"
            bOnze -> tvInfo.text = "⚠️ Equipe B está na mão de 11!"
            else -> tvInfo.text = ""
        }
    }

    private fun endGame(winner: String) {
        gameOver = true
        tvInfo.text = "🏆 $winner venceu o jogo!"
        setButtonsEnabled(false)

        AlertDialog.Builder(this)
            .setTitle("Fim de Jogo!")
            .setMessage("🏆 $winner venceu!\n\nDeseja jogar novamente?")
            .setPositiveButton("Sim") { _, _ -> restartGame() }
            .setNegativeButton("Não", null)
            .setCancelable(false)
            .show()
    }

    private fun restartGame() {
        scoreA = 0
        scoreB = 0
        gameOver = false
        tvStatusA.visibility = View.GONE
        tvStatusB.visibility = View.GONE
        tvInfo.text = ""
        setButtonsEnabled(true)
        updateUI()
    }

    private fun updateUI() {
        tvScoreA.text = scoreA.toString()
        tvScoreB.text = scoreB.toString()
    }

    private fun setButtonsEnabled(enabled: Boolean) {
        btnAdd1A.isEnabled = enabled
        btnAdd3A.isEnabled = enabled
        btnAdd1B.isEnabled = enabled
        btnAdd3B.isEnabled = enabled
    }
}