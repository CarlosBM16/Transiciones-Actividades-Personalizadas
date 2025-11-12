package com.example.transicionesactividadespersonalizadas

import android.app.ActivityOptions
import android.content.Intent
import android.os.Bundle
import android.transition.TransitionInflater
import android.transition.TransitionManager
import android.view.View
import android.view.ViewGroup
import android.view.animation.AnimationUtils
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

// REPO GIT: https://github.com/CarlosBM16/Transiciones-Actividades-Personalizadas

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

        window.enterTransition = TransitionInflater.from(this)
            .inflateTransition(R.transition.slide_from_below)

        window.sharedElementExitTransition = TransitionInflater.from(this)
            .inflateTransition(R.transition.image_transition)

        val root = findViewById<ViewGroup>(R.id.main)
        val title = findViewById<TextView>(R.id.title)
        val transition = TransitionInflater.from(this)
            .inflateTransition(R.transition.slide_from_below)

        root.post {
            TransitionManager.beginDelayedTransition(root, transition)
            title.visibility = View.VISIBLE
        }

        val imageView = findViewById<ImageView>(R.id.imageView)
        imageView.setOnClickListener {
            val intent = Intent(this, SecondActivity::class.java)

            val options = ActivityOptions.makeSceneTransitionAnimation(
                this,
                imageView,
                "image_transition"
            )

            startActivity(intent, options.toBundle())
        }
    }
}