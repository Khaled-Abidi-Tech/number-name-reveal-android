package io.github.khaledabidi42_lgtm.numbernamereveal

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var nom1: TextView
    private lateinit var nom2: TextView
    private lateinit var nom3: TextView
    private lateinit var nom4: TextView
    private lateinit var nom5: TextView
    private lateinit var nom6: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        nom1 = findViewById(R.id.nom1)
        nom2 = findViewById(R.id.nom2)
        nom3 = findViewById(R.id.nom3)
        nom4 = findViewById(R.id.nom4)
        nom5 = findViewById(R.id.nom5)
        nom6 = findViewById(R.id.nom6)

        nom1.text = "Dave"
        nom2.text = "Khaled"
        nom3.text = "Marie"
        nom4.text = "Kevin"
        nom5.text = "Sarah"
        nom6.text = "Daniel"

        nom1.visibility = View.INVISIBLE
        nom2.visibility = View.INVISIBLE
        nom3.visibility = View.INVISIBLE
        nom4.visibility = View.INVISIBLE
        nom5.visibility = View.INVISIBLE
        nom6.visibility = View.INVISIBLE

        if (savedInstanceState != null) {
            nom1.visibility = savedInstanceState.getInt("nom1", View.INVISIBLE)
            nom2.visibility = savedInstanceState.getInt("nom2", View.INVISIBLE)
            nom3.visibility = savedInstanceState.getInt("nom3", View.INVISIBLE)
            nom4.visibility = savedInstanceState.getInt("nom4", View.INVISIBLE)
            nom5.visibility = savedInstanceState.getInt("nom5", View.INVISIBLE)
            nom6.visibility = savedInstanceState.getInt("nom6", View.INVISIBLE)
        }

        findViewById<ImageView>(R.id.image1).setOnClickListener {
            afficherMasquer(nom1)
        }

        findViewById<ImageView>(R.id.image2).setOnClickListener {
            afficherMasquer(nom2)
        }

        findViewById<ImageView>(R.id.image3).setOnClickListener {
            afficherMasquer(nom3)
        }

        findViewById<ImageView>(R.id.image4).setOnClickListener {
            afficherMasquer(nom4)
        }

        findViewById<ImageView>(R.id.image5).setOnClickListener {
            afficherMasquer(nom5)
        }

        findViewById<ImageView>(R.id.image6).setOnClickListener {
            afficherMasquer(nom6)
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putInt("nom1", nom1.visibility)
        outState.putInt("nom2", nom2.visibility)
        outState.putInt("nom3", nom3.visibility)
        outState.putInt("nom4", nom4.visibility)
        outState.putInt("nom5", nom5.visibility)
        outState.putInt("nom6", nom6.visibility)

        super.onSaveInstanceState(outState)
    }

    private fun afficherMasquer(nom: TextView) {
        if (nom.visibility == View.VISIBLE) {
            nom.visibility = View.INVISIBLE
        } else {
            nom.visibility = View.VISIBLE
        }
    }
}