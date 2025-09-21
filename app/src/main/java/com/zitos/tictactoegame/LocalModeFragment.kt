package com.zitos.tictactoegame

import android.app.Dialog
import android.content.Context
import android.media.MediaPlayer
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AccelerateDecelerateInterpolator
import android.view.animation.Animation
import android.view.animation.ScaleAnimation
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment


class LocalModeFragment : Fragment() {


    private var winningCombinationForPlayer = ArrayList<Int>()
    private var winningCombinationForOpponent = ArrayList<Int>()




    // winning combinations
    private val combinationsList = java.util.ArrayList<IntArray>()

    // done boxes positions by users so users won't select the box again
    private val doneBoxes = java.util.ArrayList<String>()

    // selected boxes by players. empty fields will be replaced by player ids
    private var boxesSelectedBy = arrayOf("", "", "", "", "", "", "", "", "")

    // layouts
    private var player1Layout: LinearLayout? = null  // layouts
    private var player2Layout: LinearLayout? = null

    // ImageViews consist of cross and zero icon
    private var image1: ImageView? = null  // ImageViews consist of cross and zero icon
    private var image2: ImageView? = null  // ImageViews consist of cross and zero icon
    private var image3: ImageView? = null  // ImageViews consist of cross and zero icon
    private var image4: ImageView? = null  // ImageViews consist of cross and zero icon
    private var image5: ImageView? = null  // ImageViews consist of cross and zero icon
    private var image6: ImageView? = null  // ImageViews consist of cross and zero icon
    private var image7: ImageView? = null  // ImageViews consist of cross and zero icon
    private var image8: ImageView? = null  // ImageViews consist of cross and zero icon
    private var image9: ImageView? = null
    private var playerTurn = 1


    var playPoint = 0
    var opponentPoint = 0

    private lateinit var textOpponentPoint : TextView
    private lateinit var textPlayerPoint : TextView




    private var getTheCombination = 0






    private var isClickable = true


    private val mediaPlayer = MediaPlayer()





    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_local_mode, container, false)
    }



    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {


        // getting Layouts, TextViews, ImageViews from xml layout file to perform actions on them

        // getting Layouts, TextViews, ImageViews from xml layout file to perform actions on them
        player1Layout = view.findViewById(R.id.player1Layout)
        player2Layout = view.findViewById(R.id.player2Layout)

        image1 = view.findViewById(R.id.image1)
        image2 = view.findViewById(R.id.image2)
        image3 = view.findViewById(R.id.image3)
        image4 = view.findViewById(R.id.image4)
        image5 = view.findViewById(R.id.image5)
        image6 = view.findViewById(R.id.image6)
        image7 = view.findViewById(R.id.image7)
        image8 = view.findViewById(R.id.image8)
        image9 = view.findViewById(R.id.image9)

        // player names TextViews

        // player names TextViews
        val player1TV: TextView = view.findViewById(R.id.player1TV)
        val player2TV: TextView = view.findViewById(R.id.player2TV)

        textOpponentPoint = view.findViewById(R.id.text_opponent_point)
        textPlayerPoint = view.findViewById(R.id.text_player_point)


        // generating winning combinations

        // generating winning combinations
        combinationsList.add(intArrayOf(0, 1, 2))
        combinationsList.add(intArrayOf(3, 4, 5))
        combinationsList.add(intArrayOf(6, 7, 8))

        combinationsList.add(intArrayOf(0, 3, 6))
        combinationsList.add(intArrayOf(1, 4, 7))
        combinationsList.add(intArrayOf(2, 5, 8))

        combinationsList.add(intArrayOf(2, 4, 6))
        combinationsList.add(intArrayOf(0, 4, 8))





        // setting player name to the TextView

        // setting player name to the TextView
        player1TV.text = "You"
        player2TV.text = "Opponent"






        image1!!.setOnClickListener {

            if(isClickable) {

                if (!doneBoxes.contains("1")) {


                    isClickable = false


                    playSoundFromDrawable(requireContext(), R.raw.select_sound.toString())


                    getTheCombination = 0
                    selectBox(image1!!, 1, playerTurn, 0)


                } else {


                    playSoundFromDrawable(requireContext(), R.raw.error_sound.toString())


                }

            }
        }

        image2!!.setOnClickListener {

            if(isClickable) {

                if (!doneBoxes.contains("2")) {

                    isClickable = false


                    playSoundFromDrawable(requireContext(), R.raw.select_sound.toString())

                    getTheCombination = 1

                    selectBox(image2!!, 2, playerTurn, 1)
                } else {


                    playSoundFromDrawable(requireContext(), R.raw.error_sound.toString())


                }

            }

        }

        image3!!.setOnClickListener {

            if(isClickable) {

                if (!doneBoxes.contains("3")) {

                    isClickable = false


                    playSoundFromDrawable(requireContext(), R.raw.select_sound.toString())

                    getTheCombination = 2

                    selectBox(image3!!, 3, playerTurn, 2)
                } else {


                    playSoundFromDrawable(requireContext(), R.raw.error_sound.toString())


                }

            }

        }

        image4!!.setOnClickListener {

            if(isClickable) {

                if (!doneBoxes.contains("4")) {

                    isClickable = false


                    playSoundFromDrawable(requireContext(), R.raw.select_sound.toString())

                    getTheCombination = 3


                    selectBox(image4!!, 4, playerTurn, 3)
                } else {


                    playSoundFromDrawable(requireContext(), R.raw.error_sound.toString())


                }

            }

        }

        image5!!.setOnClickListener {

            if(isClickable) {

                if (!doneBoxes.contains("5")) {

                    isClickable = false


                    playSoundFromDrawable(requireContext(), R.raw.select_sound.toString())

                    getTheCombination = 4


                    selectBox(image5!!, 5, playerTurn, 4)
                } else {


                    playSoundFromDrawable(requireContext(), R.raw.error_sound.toString())


                }

            }
        }

        image6!!.setOnClickListener {

            if(isClickable) {

                if (!doneBoxes.contains("6")) {

                    isClickable = false


                    playSoundFromDrawable(requireContext(), R.raw.select_sound.toString())


                    getTheCombination = 5

                    selectBox(image6!!, 6, playerTurn, 5)
                } else {


                    playSoundFromDrawable(requireContext(), R.raw.error_sound.toString())


                }

            }
        }

        image7!!.setOnClickListener {

            if(isClickable) {

                if (!doneBoxes.contains("7")) {

                    isClickable = false


                    playSoundFromDrawable(requireContext(), R.raw.select_sound.toString())

                    getTheCombination = 6


                    selectBox(image7!!, 7, playerTurn, 6)
                } else {


                    playSoundFromDrawable(requireContext(), R.raw.error_sound.toString())


                }

            }
        }

        image8!!.setOnClickListener {

            if(isClickable) {

                if (!doneBoxes.contains("8")) {

                    isClickable = false


                    playSoundFromDrawable(requireContext(), R.raw.select_sound.toString())

                    getTheCombination = 7


                    selectBox(image8!!, 8, playerTurn, 7)
                } else {


                    playSoundFromDrawable(requireContext(), R.raw.error_sound.toString())


                }

            }
        }

        image9!!.setOnClickListener {

            if(isClickable) {


                if (!doneBoxes.contains("9")) {


                    isClickable = false


                    playSoundFromDrawable(requireContext(), R.raw.select_sound.toString())

                    getTheCombination = 8


                    selectBox(image9!!, 9, playerTurn, 8)
                } else {


                    playSoundFromDrawable(requireContext(), R.raw.error_sound.toString())


                }

            }
        }


    }




    fun playSoundFromDrawable(context: Context, resourceId: String) {
        // mediaPlayer.create(this, R.raw.resourceId) <- Incorrect usage of resourceId
        val soundResourceId = context.resources.getIdentifier(resourceId, "raw", context.packageName)
        mediaPlayer.reset()
        mediaPlayer.setDataSource(context, Uri.parse("android.resource://${context.packageName}/$soundResourceId"))
        mediaPlayer.prepare()
        mediaPlayer.start()
    }



    fun restartGame(){


        // isPlayerWon = false

        boxesSelectedBy = arrayOf("", "", "", "", "", "", "", "", "")



        doneBoxes.clear()
        winningCombinationForPlayer.clear()
        winningCombinationForOpponent.clear()

        image1!!.setImageResource(R.drawable.round_back_dark_blue_20)
        image2!!.setImageResource(R.drawable.round_back_dark_blue_20)
        image3!!.setImageResource(R.drawable.round_back_dark_blue_20)
        image4!!.setImageResource(R.drawable.round_back_dark_blue_20)
        image5!!.setImageResource(R.drawable.round_back_dark_blue_20)
        image6!!.setImageResource(R.drawable.round_back_dark_blue_20)
        image7!!.setImageResource(R.drawable.round_back_dark_blue_20)
        image8!!.setImageResource(R.drawable.round_back_dark_blue_20)
        image9!!.setImageResource(R.drawable.round_back_dark_blue_20)








    }





    private fun applyPlayerTurn() {
        if (playerTurn == 1) {
            player1Layout!!.setBackgroundResource(R.drawable.round_back_dark_blue_stroke)
            player2Layout!!.setBackgroundResource(R.drawable.round_back_dark_blue_20)
        } else {
            player2Layout!!.setBackgroundResource(R.drawable.round_back_dark_blue_stroke)
            player1Layout!!.setBackgroundResource(R.drawable.round_back_dark_blue_20)
        }
    }

    private fun selectBox(imageView: ImageView, selectedBoxPosition: Int, playerTurn: Int,getCombination : Int) {
        boxesSelectedBy[selectedBoxPosition - 1] = playerTurn.toString()
        if (playerTurn == 1) {

            winningCombinationForPlayer.add(getCombination)

            imageView.setImageResource(R.drawable.cross_icon)
            this.playerTurn = 0


        } else {

            winningCombinationForOpponent.add(getCombination)

            imageView.setImageResource(R.drawable.zero_icon)
            this.playerTurn = 1


        }
        doneBoxes.add(selectedBoxPosition.toString())
        applyPlayerTurn()


        checkPlayerWin()




    }







    fun animationFunctions(image : ImageView,StopAnimation : Boolean){



        val scaleAnimation = ScaleAnimation(
            0f, 1f, // X-axis scale values (from 0 to 1)
            0f, 1f, // Y-axis scale values (from 0 to 1)
            Animation.RELATIVE_TO_SELF, 0.5f, // Pivot point X-coordinate (relative to view width)
            Animation.RELATIVE_TO_SELF, 0.5f // Pivot point Y-coordinate (relative to view height)
        )

        scaleAnimation.duration = 800 // Animation duration in milliseconds
        scaleAnimation.interpolator = AccelerateDecelerateInterpolator() // Animation interpolator for smooth acceleration and deceleration

        scaleAnimation.setAnimationListener(object : Animation.AnimationListener {
            override fun onAnimationStart(animation: Animation?) {
                // Perform actions before the animation starts
            }

            override fun onAnimationEnd(animation: Animation?) {
                // Perform actions after the animation ends
                // Repeat the animation process by starting it again

                if (!StopAnimation){

                    image.startAnimation(scaleAnimation)

                }



            }

            override fun onAnimationRepeat(animation: Animation?) {
                // Not used in this example
            }
        })

        image.startAnimation(scaleAnimation)







    }






    private fun checkPlayerWin(){









        if (winningCombinationForPlayer.contains(6)&& winningCombinationForPlayer.contains(4)&& winningCombinationForPlayer.contains(2)
            ||winningCombinationForPlayer.contains(0)&& winningCombinationForPlayer.contains(4)&& winningCombinationForPlayer.contains(8)
            ||winningCombinationForPlayer.contains(2)&& winningCombinationForPlayer.contains(5)&& winningCombinationForPlayer.contains(8)
            ||winningCombinationForPlayer.contains(1)&& winningCombinationForPlayer.contains(4)&& winningCombinationForPlayer.contains(7)
            ||winningCombinationForPlayer.contains(0)&& winningCombinationForPlayer.contains(3)&& winningCombinationForPlayer.contains(6)
            ||winningCombinationForPlayer.contains(6)&& winningCombinationForPlayer.contains(7)&& winningCombinationForPlayer.contains(8)
            ||winningCombinationForPlayer.contains(3)&& winningCombinationForPlayer.contains(4)&& winningCombinationForPlayer.contains(5)
            ||winningCombinationForPlayer.contains(0)&& winningCombinationForPlayer.contains(1)&& winningCombinationForPlayer.contains(2))


        {


            val myDialogT = Dialog(requireContext())
            myDialogT.setContentView(R.layout.win_dialog_layout)
            // Set the background of the dialog to transparent
            myDialogT.window?.setBackgroundDrawableResource(android.R.color.transparent)
            val startNewBtn: Button = myDialogT.findViewById(R.id.startNewBtn)
            val messageTV: TextView = myDialogT.findViewById(R.id.messageTV)
            // val img_coffee_animation : ImageView = myDialog2.findViewById(R.id.img_coffee_animation)
            messageTV.text = "You won the game"
            myDialogT.setCancelable(false)
            startNewBtn.setBackgroundColor(ContextCompat.getColor(requireContext(), R.color.color_player))


            myDialogT.show()

            playSoundFromDrawable(requireContext(), R.raw.win_sound.toString())


            startNewBtn.setOnClickListener {


                isClickable = true




                animationFunctions(image1!!,true)
                animationFunctions(image2!!,true)
                animationFunctions(image3!!,true)
                animationFunctions(image4!!,true)
                animationFunctions(image5!!,true)
                animationFunctions(image6!!,true)
                animationFunctions(image7!!,true)
                animationFunctions(image8!!,true)
                animationFunctions(image9!!,true)





                restartGame()
                myDialogT.dismiss()


                playPoint++
                textPlayerPoint.text = playPoint.toString()


            }





        }else{






            if (winningCombinationForOpponent.contains(6)&& winningCombinationForOpponent.contains(4)&& winningCombinationForOpponent.contains(2)
                ||winningCombinationForOpponent.contains(0)&& winningCombinationForOpponent.contains(4)&& winningCombinationForOpponent.contains(8)
                ||winningCombinationForOpponent.contains(2)&& winningCombinationForOpponent.contains(5)&& winningCombinationForOpponent.contains(8)
                ||winningCombinationForOpponent.contains(1)&& winningCombinationForOpponent.contains(4)&& winningCombinationForOpponent.contains(7)
                ||winningCombinationForOpponent.contains(0)&& winningCombinationForOpponent.contains(3)&& winningCombinationForOpponent.contains(6)
                ||winningCombinationForOpponent.contains(6)&& winningCombinationForOpponent.contains(7)&& winningCombinationForOpponent.contains(8)
                ||winningCombinationForOpponent.contains(3)&& winningCombinationForOpponent.contains(4)&& winningCombinationForOpponent.contains(5)
                ||winningCombinationForOpponent.contains(0)&& winningCombinationForOpponent.contains(1)&& winningCombinationForOpponent!!.contains(2))


            {




                val myDialogT = Dialog(requireContext())
                myDialogT.setContentView(R.layout.win_dialog_layout)
                // Set the background of the dialog to transparent
                myDialogT.window?.setBackgroundDrawableResource(android.R.color.transparent)
                val startNewBtn: Button = myDialogT.findViewById(R.id.startNewBtn)
                val messageTV: TextView = myDialogT.findViewById(R.id.messageTV)
                // val img_coffee_animation : ImageView = myDialog2.findViewById(R.id.img_coffee_animation)
                messageTV.text = "Opponent won the game"
                myDialogT.setCancelable(false)
                startNewBtn.setBackgroundColor(ContextCompat.getColor(requireContext(), R.color.color_opponent))

                myDialogT.show()

                playSoundFromDrawable(requireContext(), R.raw.win_sound.toString())



                startNewBtn.setOnClickListener {


                    isClickable = true



                    animationFunctions(image1!!,true)
                    animationFunctions(image2!!,true)
                    animationFunctions(image3!!,true)
                    animationFunctions(image4!!,true)
                    animationFunctions(image5!!,true)
                    animationFunctions(image6!!,true)
                    animationFunctions(image7!!,true)
                    animationFunctions(image8!!,true)
                    animationFunctions(image9!!,true)






                    restartGame()
                    myDialogT.dismiss()

                    opponentPoint++
                    textOpponentPoint.text = opponentPoint.toString()


                }





            }else{



                isClickable = true



                // over the game if there is no box left to be selected
                if (doneBoxes.size == 9) {




                    val myDialogT = Dialog(requireContext())
                    myDialogT.setContentView(R.layout.win_dialog_layout)
                    // Set the background of the dialog to transparent
                    myDialogT.window?.setBackgroundDrawableResource(android.R.color.transparent)
                    val startNewBtn: Button = myDialogT.findViewById(R.id.startNewBtn)
                    val messageTV: TextView = myDialogT.findViewById(R.id.messageTV)
                    // val img_coffee_animation : ImageView = myDialog2.findViewById(R.id.img_coffee_animation)
                    messageTV.text = "Draw"
                    myDialogT.setCancelable(false)

                    myDialogT.show()

                    playSoundFromDrawable(requireContext(), R.raw.win_sound.toString())



                    startNewBtn.setOnClickListener {


                        isClickable = true





                        animationFunctions(image1!!,true)
                        animationFunctions(image2!!,true)
                        animationFunctions(image3!!,true)
                        animationFunctions(image4!!,true)
                        animationFunctions(image5!!,true)
                        animationFunctions(image6!!,true)
                        animationFunctions(image7!!,true)
                        animationFunctions(image8!!,true)
                        animationFunctions(image9!!,true)




                        restartGame()
                        myDialogT.dismiss()



                    }


                }





            }





        }

















        if (winningCombinationForPlayer.contains(0)&& winningCombinationForPlayer.contains(1)&& winningCombinationForPlayer.contains(2)){


            animationFunctions(image1!!,false)


            Handler().postDelayed({

                animationFunctions(image2!!,false)


            },200)

            Handler().postDelayed({

                animationFunctions(image3!!,false)


            },300)




        }


        if (winningCombinationForPlayer.contains(3)&& winningCombinationForPlayer.contains(4)&& winningCombinationForPlayer.contains(5)){


            animationFunctions(image4!!,false)


            Handler().postDelayed({

                animationFunctions(image5!!,false)


            },200)

            Handler().postDelayed({

                animationFunctions(image6!!,false)


            },300)



        }


        if (winningCombinationForPlayer.contains(6)&& winningCombinationForPlayer.contains(7)&& winningCombinationForPlayer.contains(8)){


            animationFunctions(image7!!,false)


            Handler().postDelayed({

                animationFunctions(image8!!,false)


            },200)

            Handler().postDelayed({

                animationFunctions(image9!!,false)


            },300)





        }


        if (winningCombinationForPlayer.contains(0)&& winningCombinationForPlayer.contains(3)&& winningCombinationForPlayer.contains(6)){


            animationFunctions(image1!!,false)


            Handler().postDelayed({

                animationFunctions(image4!!,false)


            },200)

            Handler().postDelayed({

                animationFunctions(image7!!,false)


            },300)




        }

        if (winningCombinationForPlayer.contains(1)&& winningCombinationForPlayer.contains(4)&& winningCombinationForPlayer.contains(7)){


            animationFunctions(image2!!,false)


            Handler().postDelayed({

                animationFunctions(image5!!,false)


            },200)

            Handler().postDelayed({

                animationFunctions(image8!!,false)


            },300)



        }

        if (winningCombinationForPlayer.contains(2)&& winningCombinationForPlayer.contains(5)&& winningCombinationForPlayer.contains(8)){


            animationFunctions(image3!!,false)


            Handler().postDelayed({

                animationFunctions(image6!!,false)


            },200)

            Handler().postDelayed({

                animationFunctions(image9!!,false)


            },300)





        }


        if (winningCombinationForPlayer.contains(0)&& winningCombinationForPlayer.contains(4)&& winningCombinationForPlayer.contains(8)){


            animationFunctions(image1!!,false)


            Handler().postDelayed({

                animationFunctions(image5!!,false)


            },200)

            Handler().postDelayed({

                animationFunctions(image9!!,false)


            },300)




        }

        if (winningCombinationForPlayer.contains(6)&& winningCombinationForPlayer.contains(4)&& winningCombinationForPlayer.contains(2)){



            animationFunctions(image7!!,false)


            Handler().postDelayed({

                animationFunctions(image5!!,false)


            },200)

            Handler().postDelayed({

                animationFunctions(image3!!,false)


            },300)



        }









        if (winningCombinationForOpponent.contains(0)&& winningCombinationForOpponent.contains(1)&& winningCombinationForOpponent.contains(2)){




            animationFunctions(image1!!,false)


            Handler().postDelayed({

                animationFunctions(image2!!,false)


            },200)

            Handler().postDelayed({

                animationFunctions(image3!!,false)


            },300)




        }


        if (winningCombinationForOpponent.contains(3)&& winningCombinationForOpponent.contains(4)&& winningCombinationForOpponent.contains(5)){


            animationFunctions(image4!!,false)


            Handler().postDelayed({

                animationFunctions(image5!!,false)


            },200)

            Handler().postDelayed({

                animationFunctions(image6!!,false)


            },300)



        }


        if (winningCombinationForOpponent.contains(6)&& winningCombinationForOpponent.contains(7)&& winningCombinationForOpponent.contains(8)){


            animationFunctions(image7!!,false)


            Handler().postDelayed({

                animationFunctions(image8!!,false)


            },200)

            Handler().postDelayed({

                animationFunctions(image9!!,false)


            },300)





        }


        if (winningCombinationForOpponent.contains(0)&& winningCombinationForOpponent.contains(3)&& winningCombinationForOpponent.contains(6)){


            animationFunctions(image1!!,false)


            Handler().postDelayed({

                animationFunctions(image4!!,false)


            },200)

            Handler().postDelayed({

                animationFunctions(image7!!,false)


            },300)




        }

        if (winningCombinationForOpponent.contains(1)&& winningCombinationForOpponent.contains(4)&& winningCombinationForOpponent.contains(7)){


            animationFunctions(image2!!,false)


            Handler().postDelayed({

                animationFunctions(image5!!,false)


            },200)

            Handler().postDelayed({

                animationFunctions(image8!!,false)


            },300)



        }

        if (winningCombinationForOpponent.contains(2)&& winningCombinationForOpponent.contains(5)&& winningCombinationForOpponent.contains(8)){


            animationFunctions(image3!!,false)


            Handler().postDelayed({

                animationFunctions(image6!!,false)


            },200)

            Handler().postDelayed({

                animationFunctions(image9!!,false)


            },300)





        }


        if (winningCombinationForOpponent.contains(0)&& winningCombinationForOpponent.contains(4)&& winningCombinationForOpponent.contains(8)){


            animationFunctions(image1!!,false)


            Handler().postDelayed({

                animationFunctions(image5!!,false)


            },200)

            Handler().postDelayed({

                animationFunctions(image9!!,false)


            },300)




        }

        if (winningCombinationForOpponent.contains(6)&& winningCombinationForOpponent.contains(4)&& winningCombinationForOpponent.contains(2)){



            animationFunctions(image7!!,false)


            Handler().postDelayed({

                animationFunctions(image5!!,false)


            },200)

            Handler().postDelayed({

                animationFunctions(image3!!,false)


            },300)



        }







    }






}