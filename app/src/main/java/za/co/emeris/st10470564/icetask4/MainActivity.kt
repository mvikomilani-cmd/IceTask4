package za.co.emeris.st10470564.icetask4

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Switch

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // get the button using the id we set on the user interface
        val clickMeButton = findViewById<Button>(R.id.clickMeButton)
        // get the text view and edit text
        val welcomeTextView = findViewById<TextView>(R.id.welcomeTextView)
        val nameEditText = findViewById<EditText>(R.id.nameEditText)
        // get the switch that turns on the Xhosa greeting
        val zuluSwitch = findViewById<Switch>(R.id.XhosaSwitch)

        // add code to the button that happens when it is clicked
        clickMeButton?.setOnClickListener {
            val name = nameEditText.text.toString()
            val greeting = if (zuluSwitch?.isChecked == true) {
                "Molweni, $name!"
            } else {
                "Greetings, $name!"
            }
            welcomeTextView.text = greeting
        }
    }
}