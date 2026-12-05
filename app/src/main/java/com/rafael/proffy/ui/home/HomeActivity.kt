package com.rafael.proffy.ui.home

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.Toast
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.rafael.proffy.databinding.ActivityHomeBinding
import com.rafael.proffy.ui.teacherList.TeacherListActivity

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT)
        )

        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.hide()

        setupWindowInsets()
        setupListeners()
    }

    private fun setupWindowInsets() {
        val headerInitialPaddingLeft = binding.containerHeader.paddingLeft
        val headerInitialPaddingTop = binding.containerHeader.paddingTop
        val headerInitialPaddingRight = binding.containerHeader.paddingRight
        val headerInitialPaddingBottom = binding.containerHeader.paddingBottom
        val mainInitialPaddingBottom = binding.main.paddingBottom

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())

            binding.containerHeader.setPadding(
                headerInitialPaddingLeft,
                headerInitialPaddingTop + systemBars.top,
                headerInitialPaddingRight,
                headerInitialPaddingBottom
            )

            view.setPadding(
                systemBars.left,
                view.paddingTop,
                systemBars.right,
                mainInitialPaddingBottom + systemBars.bottom
            )

            insets
        }
    }

    private fun setupListeners() {
        binding.cardStudy.setOnClickListener {
            val intent = Intent(this, TeacherListActivity::class.java)
            startActivity(intent)
        }

        binding.cardGiveClasses.setOnClickListener {
            Toast.makeText(
                this,
                "Funcionalidade 'Dar aulas' em desenvolvimento",
                Toast.LENGTH_SHORT
            ).show()
        }

        binding.buttonLogout.setOnClickListener {
            Toast.makeText(
                this,
                "Sessão encerrada",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
