package com.zitos.tictactoegame

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {


    private lateinit var linerSinglePlayer : LinearLayout
    private lateinit var linearFragmentHolder : LinearLayout
    private lateinit var linearGameType : LinearLayout
    private lateinit var  singlePlayerBtn : Button

    private lateinit var buttonOpenGame : Button
    private lateinit var buttonChangGame : Button
    private lateinit var localModeBtn :Button




    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        buttonOpenGame = findViewById(R.id.button_open_game)
        buttonOpenGame.setBackgroundColor(ContextCompat.getColor(this, R.color.red))

        buttonChangGame = findViewById(R.id.button_chang_game)
        buttonChangGame.setBackgroundColor(ContextCompat.getColor(this, R.color.red))
        buttonChangGame.visibility = View.GONE

        singlePlayerBtn = findViewById(R.id.singlePlayerBtn)



        linearFragmentHolder = findViewById(R.id.linear_fragment_holder)
        linerSinglePlayer = findViewById(R.id.liner_single_player)
        linearGameType = findViewById(R.id.linear_game_type)
        localModeBtn = findViewById(R.id.localModeBtn)

        linearFragmentHolder.visibility = View.GONE
        linerSinglePlayer.visibility = View.GONE
        linearGameType.visibility = View.GONE





        var isOpen = false
        buttonOpenGame.setOnClickListener{


            if (!isOpen){

                isOpen = true
                linearGameType.visibility = View.VISIBLE


            }else{

                isOpen = false
                linearGameType.visibility = View.GONE


            }

        }



        singlePlayerBtn.setOnClickListener{


            linerSinglePlayer.visibility = View.VISIBLE
            linearFragmentHolder.visibility = View.GONE
            linearGameType.visibility = View.GONE

            buttonOpenGame.visibility = View.GONE
            buttonChangGame.visibility = View.VISIBLE


        }


        localModeBtn.setOnClickListener{


            linerSinglePlayer.visibility = View.GONE
            linearFragmentHolder.visibility = View.VISIBLE
            linearGameType.visibility = View.GONE

            buttonOpenGame.visibility = View.GONE
            buttonChangGame.visibility = View.VISIBLE


        }



        buttonChangGame.setOnClickListener {


            linerSinglePlayer.visibility = View.GONE
            linearFragmentHolder.visibility = View.GONE
            linearGameType.visibility = View.GONE

            buttonOpenGame.visibility = View.VISIBLE
            buttonChangGame.visibility = View.GONE

            isOpen = false



        }



    }
}