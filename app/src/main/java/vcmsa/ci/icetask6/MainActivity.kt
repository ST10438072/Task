package vcmsa.ci.icetask6

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    var weather: EditText? = null
    var checkbutton: Button? = null
    var suggestiontext: TextView? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val weather = findViewById<View>(R.id.weatherInput) as EditText
        val checkbutton = findViewById<View>(R.id.checkButton) as Button
        val suggestiontext = findViewById<View>(R.id.suggestionText) as TextView

        checkbutton!!.setOnClickListener {
            val weather = weather!!.text.toString()
            val day:String

            if (weather.lowercase()=="sunny"){
                day =  "Wear a light dress or shorts."
            }
            else if( weather.lowercase()=="rainy"){
                day =   "Don't forget your raincoat and waterproof shoes!"
            }
            else if( weather.lowercase()=="cold"){
                day =   "Opt for a warm coat and boots."
            }
            else if( weather.lowercase()=="windy"){
                day =   "A jacket is a good choice."
            }
            else{
                day = "Invalid input. Please enter a valid weather."
            }
            suggestiontext!!.text = "$day"
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}