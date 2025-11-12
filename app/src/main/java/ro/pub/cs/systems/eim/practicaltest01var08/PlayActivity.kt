
package ro.pub.cs.systems.eim.practicaltest01var08

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class PlayActivity : AppCompatActivity() {

    private lateinit var riddleTextView: TextView
    private lateinit var answerEditText: EditText
    private lateinit var checkButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_play)
        riddleTextView = findViewById(R.id.btnMonday)
        answerEditText = findViewById(R.id.btnTuesday)
        checkButton = findViewById(R.id.btnWednesday)

        val riddle = intent.getStringExtra("RIDDLE")
        val answer = intent.getStringExtra("ANSWER")

        riddleTextView.text = riddle
        answerEditText.setText(answer)
    }
}