package com.example.app1_moodweathercalculator

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity


class MainActivity : AppCompatActivity() {

    private var selectedMood: String? = null
    private var selectedWeather: String? = null

    private lateinit var inputDisplay: TextView
    private lateinit var resultDisplay: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        inputDisplay = findViewById(R.id.inputDisplay)
        resultDisplay = findViewById(R.id.resultDisplay)

        setupMoodButtons()
        setupWeatherButtons()
        setupEqualButton()
        showInstructions()
    }

    private fun showInstructions() {
        AlertDialog.Builder(this)
            .setTitle("How to use Mood Weather Calculator ☁️:")
            .setMessage(
                "1. Select a Mood 😄😢😡😌\n" +
                        "2. Select a Weather ☀️🌧️☁️⛈️\n" +
                        "3. Press '=' to generate your emotional forecast\n\n" +
                        "Tip: Some combinations have funny alternate results!"
            )
            .setPositiveButton("Got it!") { dialog, _ ->
                dialog.dismiss()
            }
            .setCancelable(false)
            .show()
    }

    private fun updateDisplay() {
        val mood = selectedMood ?: "Mood"
        val weather = selectedWeather ?: "Weather"

        inputDisplay.text = "$mood + $weather"
    }

    private fun setupMoodButtons() {

        val excited = findViewById<Button>(R.id.excitedBtn)
        val calm = findViewById<Button>(R.id.calmBtn)
        val sad = findViewById<Button>(R.id.sadBtn)
        val angry = findViewById<Button>(R.id.angryBtn)

        val moodButtons = listOf(excited, calm, sad, angry)

        excited.setOnClickListener {
            selectedMood = "Excited"
            selectOnly(excited, moodButtons)
            updateDisplay()
        }

        calm.setOnClickListener {
            selectedMood = "Calm"
            selectOnly(calm, moodButtons)
            updateDisplay()
        }

        sad.setOnClickListener {
            selectedMood = "Sad"
            selectOnly(sad, moodButtons)
            updateDisplay()
        }

        angry.setOnClickListener {
            selectedMood = "Angry"
            selectOnly(angry, moodButtons)
            updateDisplay()
        }
    }

    private fun setupWeatherButtons() {

        val sunny = findViewById<Button>(R.id.sunnyBtn)
        val cloudy = findViewById<Button>(R.id.cloudyBtn)
        val rainy = findViewById<Button>(R.id.rainyBtn)
        val stormy = findViewById<Button>(R.id.stormyBtn)

        val weatherButtons = listOf(sunny, cloudy, rainy, stormy)

        sunny.setOnClickListener {
            selectedWeather = "Sunny"
            selectOnly(sunny, weatherButtons)
            updateDisplay()
        }

        cloudy.setOnClickListener {
            selectedWeather = "Cloudy"
            selectOnly(cloudy, weatherButtons)
            updateDisplay()
        }

        rainy.setOnClickListener {
            selectedWeather = "Rainy"
            selectOnly(rainy, weatherButtons)
            updateDisplay()
        }

        stormy.setOnClickListener {
            selectedWeather = "Stormy"
            selectOnly(stormy, weatherButtons)
            updateDisplay()
        }
    }

    private fun selectOnly(selected: Button, group: List<Button>) {
        group.forEach {
            it.isSelected = false
            it.invalidate()
        }

        selected.isSelected = true
        selected.invalidate()
    }

    private fun pick(vararg options: String): String {
        return options.random()
    }
    private fun setupEqualButton() {

        val equalBtn = findViewById<Button>(R.id.equalBtn)

        equalBtn.setOnClickListener {

            val result = when {
                selectedMood == "Excited" && selectedWeather == "Cloudy" ->
                    pick("Buzzing Haze ⚡☁️", "My Hero Academia OP 2 🎶⚡")

                selectedMood == "Excited" && selectedWeather == "Sunny" ->
                    pick("Blazing High 🔥☀️", "Avdol: Magician's Red! 🔥🔥")

                selectedMood == "Excited" && selectedWeather == "Rainy" ->
                    pick("Full-Charged Drizzle ⚡🌧️", "Pikachu, use Thunder! ⚡🐭")

                selectedMood == "Excited" && selectedWeather == "Stormy" ->
                    pick("Energetic Hurricane 🌪️⚡", "Gotta' go fast!™ 💨⚡")

                selectedMood == "Calm" && selectedWeather == "Rainy" ->
                    pick("Lo-Fi Drizzle 🌧️🎧", "Average day in the Philippines 🇵🇭🌧️")

                selectedMood == "Calm" && selectedWeather == "Sunny" ->
                    pick("Golden Wind ☀️🌬️", "Average day in the UAE? 🇦🇪☀️")

                selectedMood == "Calm" && selectedWeather == "Cloudy" ->
                    pick("Gentle Grey ☁️😌", "ZZZ... 😴☁️")

                selectedMood == "Calm" && selectedWeather == "Stormy" ->
                    pick("Eye of the Storm 🌩️🌀", "I am the storm that is approaching ⚔️🌩️")

                selectedMood == "Angry" && selectedWeather == "Rainy" ->
                    pick("Raging Torrent 🌧️🔥", "Water Breathing: Tenth Form, Constant Flux 🌊⚔️")

                selectedMood == "Angry" && selectedWeather == "Sunny" ->
                    pick("Furious Heatwave 🔥☀️", "Sun Breathing: Thirteenth Form 🌞⚔️")

                selectedMood == "Angry" && selectedWeather == "Cloudy" ->
                    pick("Brewing Storms ☁️⚡", "An average moment after a tragic character death... 😭☁️")

                selectedMood == "Angry" && selectedWeather == "Stormy" ->
                    pick("Violent Tempests 🌪️🔥", "A lot of Thunderclap and Flashes huh? ⚡🌩️")

                selectedMood == "Sad" && selectedWeather == "Rainy" ->
                    pick("Weeping Rain 🌧️😢", "Vogel im Käfig fits this for sure 🎻🌧️")

                selectedMood == "Sad" && selectedWeather == "Sunny" ->
                    pick("Bittersweet Sunshine ☀️😔", "Ripples of Past Reverie... 🌅🎶")

                selectedMood == "Sad" && selectedWeather == "Cloudy" ->
                    pick("Sullen Skies ☁️😞", "You should try listening to Call of Silence 🎧☁️")

                selectedMood == "Sad" && selectedWeather == "Stormy" ->
                    pick("Angsty Vale 🌩️😢", "Idk it's sad and it's stormy... 🌧️🌪️")

                else -> "Unknown Forecast 🤔"
            }

            resultDisplay.text = result
        }

    }
}