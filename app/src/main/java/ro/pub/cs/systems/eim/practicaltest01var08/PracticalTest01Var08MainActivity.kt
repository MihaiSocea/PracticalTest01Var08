package ro.pub.cs.systems.eim.practicaltest01var08

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity

class PracticalTest01Var08MainActivity : AppCompatActivity() {

    private lateinit var input1: EditText
    private lateinit var input2: EditText
    private lateinit var playButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_practical_test01_var08_main)

        input1 = findViewById(R.id.btnMonday)
        input2 = findViewById(R.id.btnTuesday)
        playButton = findViewById(R.id.btnWednesday)

        input1.setText("0")
        input2.setText("0")

        val activityResultsLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                Toast.makeText(this, "The activity returned with result OK", Toast.LENGTH_LONG).show()
            } else if (result.resultCode == Activity.RESULT_CANCELED) {
                Toast.makeText(this, "The activity returned with result CANCELED", Toast.LENGTH_LONG).show()
            }
        }

        playButton.setOnClickListener {
            val riddleText = input1.text.toString()
            val answerText = input2.text.toString()

            val intent = Intent(this, PlayActivity::class.java)
            intent.putExtra("RIDDLE", riddleText)
            intent.putExtra("ANSWER", answerText)

            activityResultsLauncher.launch(intent)
        }
    }
}