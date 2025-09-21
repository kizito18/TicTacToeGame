package com.zitos.tictactoegame

import android.app.Dialog
import android.content.Context
import android.media.MediaPlayer
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.util.Log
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
import java.util.*


class ComputerModeFragment : Fragment() {



    private var winningCombinationForPlayer = ArrayList<Int>()
    private var winningCombinationForComputer = ArrayList<Int>()
    private var getTheCombination = 0





    private val computerTurns = intArrayOf(1, 3, 2, 9, 5, 7, 4, 6, 8)
    private val computerTurns2 = intArrayOf(3, 7, 5, 1, 4, 9, 2, 6, 8)
    private val computerTurns3 = intArrayOf(1, 5, 9, 7, 5, 3, 2, 4, 6)
    private val computerTurns4 = intArrayOf(1, 7, 4, 3, 5, 9, 8, 6, 2)

    // winning combinations
    private val combinationsList = ArrayList<IntArray>()
    // done boxes positions by users so users won't select the box again
    private val doneBoxes = ArrayList<String>()
    // selected boxes by players. empty fields will be replaced by player ids
    private var boxesSelectedBy = arrayOf("", "", "", "", "", "", "", "", "")
    // layouts
    private lateinit var player1Layout: LinearLayout
    private lateinit var player2Layout: LinearLayout
    // ImageViews consist of cross and zero icon
    private lateinit var image1: ImageView // ImageViews consist of cross and zero icon
    private lateinit var image2: ImageView // ImageViews consist of cross and zero icon
    private lateinit var image3: ImageView // ImageViews consist of cross and zero icon
    private lateinit var image4: ImageView // ImageViews consist of cross and zero icon
    private lateinit var image5: ImageView // ImageViews consist of cross and zero icon
    private lateinit var image6: ImageView // ImageViews consist of cross and zero icon
    private lateinit var image7: ImageView // ImageViews consist of cross and zero icon
    private lateinit var image8: ImageView // ImageViews consist of cross and zero icon
    private lateinit var image9: ImageView
    private var playerTurn = 1
    private var data: IntArray? = null

    private val random = Random()
    private val positionRandom = random.nextInt(4)
    private val handlerGAME = Handler()
    private val handlerGAMEwin = Handler()
    private val  handlerGAMEclickable = Handler()


    var playPoint = 0
    var computerPoint = 0


    private lateinit var textComputerPoint : TextView
    private lateinit var textPlayerPoint : TextView



    private var isClickable = true

    private var mediaPlayer = MediaPlayer()







    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_computer_mode, container, false)
    }






    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {





        textComputerPoint = view.findViewById(R.id.text_computer_point)
        textPlayerPoint = view.findViewById(R.id.text_player_point)







        //GAME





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
        val player1TV = view.findViewById<TextView>(R.id.player1TV)
        val player2TV = view.findViewById<TextView>(R.id.player2TV)


        if (positionRandom == 0) {
            data = computerTurns
        } else
            if (positionRandom == 1) {
                data = computerTurns2

            } else
                if (positionRandom == 2) {
                    data = computerTurns3

                } else {

                    data = computerTurns4
                }

        Log.e("klajsfkljafssaf", "asd" + Arrays.toString(data))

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
        player1TV.text = "You"// player id or name
        player2TV.text = "Computer"






        image1.setOnClickListener {


            if(isClickable) {

                if (!doneBoxes.contains("1")) {


                    isClickable = false


                    playSoundFromDrawable(requireActivity(), R.raw.select_sound.toString())


                    getTheCombination = 0
                    selectBox(image1, 1, playerTurn, 0)


                } else {


                    playSoundFromDrawable(requireActivity(), R.raw.error_sound.toString())


                }

            }
        }

        image2.setOnClickListener {

            if(isClickable) {

                if (!doneBoxes.contains("2")) {

                    isClickable = false


                    playSoundFromDrawable(requireActivity(), R.raw.select_sound.toString())

                    getTheCombination = 1

                    selectBox(image2, 2, playerTurn, 1)
                } else {


                    playSoundFromDrawable(requireActivity(), R.raw.error_sound.toString())


                }

            }

        }

        image3.setOnClickListener {

            if(isClickable) {

                if (!doneBoxes.contains("3")) {

                    isClickable = false


                    playSoundFromDrawable(requireActivity(), R.raw.select_sound.toString())

                    getTheCombination = 2

                    selectBox(image3, 3, playerTurn, 2)
                } else {


                    playSoundFromDrawable(requireActivity(), R.raw.error_sound.toString())


                }

            }

        }

        image4.setOnClickListener {

            if(isClickable) {

                if (!doneBoxes.contains("4")) {

                    isClickable = false


                    playSoundFromDrawable(requireActivity(), R.raw.select_sound.toString())

                    getTheCombination = 3


                    selectBox(image4, 4, playerTurn, 3)
                } else {


                    playSoundFromDrawable(requireActivity(), R.raw.error_sound.toString())


                }

            }

        }

        image5.setOnClickListener {

            if(isClickable) {

                if (!doneBoxes.contains("5")) {

                    isClickable = false


                    playSoundFromDrawable(requireActivity(), R.raw.select_sound.toString())

                    getTheCombination = 4


                    selectBox(image5, 5, playerTurn, 4)
                } else {


                    playSoundFromDrawable(requireActivity(), R.raw.error_sound.toString())


                }

            }
        }

        image6.setOnClickListener {

            if(isClickable) {

                if (!doneBoxes.contains("6")) {

                    isClickable = false


                    playSoundFromDrawable(requireActivity(), R.raw.select_sound.toString())


                    getTheCombination = 5

                    selectBox(image6, 6, playerTurn, 5)
                } else {


                    playSoundFromDrawable(requireActivity(), R.raw.error_sound.toString())


                }

            }
        }

        image7.setOnClickListener {

            if(isClickable) {

                if (!doneBoxes.contains("7")) {

                    isClickable = false


                    playSoundFromDrawable(requireActivity(), R.raw.select_sound.toString())

                    getTheCombination = 6


                    selectBox(image7, 7, playerTurn, 6)
                } else {


                    playSoundFromDrawable(requireActivity(), R.raw.error_sound.toString())


                }

            }
        }

        image8.setOnClickListener {

            if(isClickable) {

                if (!doneBoxes.contains("8")) {

                    isClickable = false


                    playSoundFromDrawable(requireActivity(), R.raw.select_sound.toString())

                    getTheCombination = 7


                    selectBox(image8, 8, playerTurn, 7)
                } else {


                    playSoundFromDrawable(requireActivity(), R.raw.error_sound.toString())


                }

            }
        }

        image9.setOnClickListener {

            if (isClickable) {


                if (!doneBoxes.contains("9")) {


                    isClickable = false


                    playSoundFromDrawable(requireActivity(), R.raw.select_sound.toString())

                    getTheCombination = 8


                    selectBox(image9, 9, playerTurn, 8)
                } else {


                    playSoundFromDrawable(requireActivity(), R.raw.error_sound.toString())


                }


            }
        }

















    }







    fun restartGame(){



        boxesSelectedBy = arrayOf("", "", "", "", "", "", "", "", "")

        doneBoxes.clear()
        winningCombinationForPlayer.clear()
        winningCombinationForComputer.clear()


        image1.setImageResource(R.drawable.round_back_dark_blue_20)
        image2.setImageResource(R.drawable.round_back_dark_blue_20)
        image3.setImageResource(R.drawable.round_back_dark_blue_20)
        image4.setImageResource(R.drawable.round_back_dark_blue_20)
        image5.setImageResource(R.drawable.round_back_dark_blue_20)
        image6.setImageResource(R.drawable.round_back_dark_blue_20)
        image7.setImageResource(R.drawable.round_back_dark_blue_20)
        image8.setImageResource(R.drawable.round_back_dark_blue_20)
        image9.setImageResource(R.drawable.round_back_dark_blue_20)




        data = if(positionRandom == 0) {
            computerTurns
        } else {
            if (positionRandom == 1) {
                computerTurns2
            } else {
                if (positionRandom == 2) {
                    computerTurns3
                } else {
                    computerTurns4
                }
            }
        }




        applyPlayerTurn()




    }







    fun playSoundFromDrawable(context: Context, resourceId: String) {
        // mediaPlayer.create(this, R.raw.resourceId) <- Incorrect usage of resourceId
        val soundResourceId = context.resources.getIdentifier(resourceId, "raw", context.packageName)
        mediaPlayer.reset()
        mediaPlayer.setDataSource(context, Uri.parse("android.resource://${context.packageName}/$soundResourceId"))
        mediaPlayer.prepare()
        mediaPlayer.start()
    }








    private fun applyPlayerTurn() {
        if (playerTurn == 1) {
            player1Layout.setBackgroundResource(R.drawable.round_back_dark_blue_stroke)
            player2Layout.setBackgroundResource(R.drawable.round_back_dark_blue_20)
        } else {
            player2Layout.setBackgroundResource(R.drawable.round_back_dark_blue_stroke)
            player1Layout.setBackgroundResource(R.drawable.round_back_dark_blue_20)
            if (doneBoxes.size < 9) {
                performComputer()
            }
        }
    }


    private fun selectBox(imageView: ImageView, selectedBoxPosition: Int, playerTurn: Int,getCombination : Int) {
        boxesSelectedBy[selectedBoxPosition - 1] = playerTurn.toString()
        if (playerTurn == 1) {

            winningCombinationForPlayer.add(getCombination)
            imageView.setImageResource(R.drawable.cross_icon)
            this.playerTurn = 0


        } else {

            winningCombinationForComputer.add(getCombination)

            imageView.setImageResource(R.drawable.zero_icon)
            this.playerTurn = 1


        }
        doneBoxes.add(selectedBoxPosition.toString())



        checkPlayerWin()





    }

    private fun performComputer() {
        var combination = IntArray(0)
        var selectedToWin = 0

        // check winning combination of computer
        for (i in combinationsList.indices) {
            combination = combinationsList[i]
            selectedToWin = 0
            if (boxesSelectedBy[combination[0]] == 2.toString()) {
                if (boxesSelectedBy[combination[1]] != 1.toString() && boxesSelectedBy[combination[2]] != 1.toString()) {
                    selectedToWin++
                }
            }
            if (boxesSelectedBy[combination[1]] == 2.toString()) {
                if (boxesSelectedBy[combination[0]] != 1.toString() && boxesSelectedBy[combination[2]] != 1.toString()) {
                    selectedToWin++
                }
            }
            if (boxesSelectedBy[combination[2]] == 2.toString()) {
                if (boxesSelectedBy[combination[1]] != 1.toString() && boxesSelectedBy[combination[0]] != 1.toString()) {
                    selectedToWin++
                }
            }
            if (selectedToWin == 2) {

                break
            }
        }
        if (selectedToWin != 2) {

            // prevent opponent from winning
            for (i in combinationsList.indices) {
                combination = combinationsList[i]
                selectedToWin = 0
                if (boxesSelectedBy[combination[0]] == 1.toString()) {
                    if (boxesSelectedBy[combination[1]] != 2.toString() && boxesSelectedBy[combination[2]] != 2.toString()) {
                        selectedToWin++
                    }
                }
                if (boxesSelectedBy[combination[1]] == 1.toString()) {
                    if (boxesSelectedBy[combination[0]] != 2.toString() && boxesSelectedBy[combination[2]] != 2.toString()) {
                        selectedToWin++
                    }
                }
                if (boxesSelectedBy[combination[2]] == 1.toString()) {
                    if (boxesSelectedBy[combination[1]] != 2.toString() && boxesSelectedBy[combination[0]] != 2.toString()) {
                        selectedToWin++
                    }
                }
                if (selectedToWin == 2) {
                    break
                }
            }
        }
        if (selectedToWin != 2) {
            for (l in 1..data!!.size) {
                if (!doneBoxes.contains(data!![l].toString())) {
                    selectBoxOfComputer(data!![l])
                    break
                }
            }
        } else {
            for (i in combination) {
                if (!doneBoxes.contains((i + 1).toString())) {
                    selectBoxOfComputer(i + 1)
                    break
                }
            }
        }
    }

    private fun selectBoxOfComputer(l: Int) {

        isClickable = false


        handlerGAME.postDelayed({
            if (l == 1) {

                playSoundFromDrawable(requireActivity(), R.raw.select_sound.toString())

                getTheCombination = 0
                selectBox(image1, l, 2,0)

            } else if (l == 2) {

                playSoundFromDrawable(requireActivity(), R.raw.select_sound.toString())

                getTheCombination = 1
                selectBox(image2, l, 2,1)

            } else if (l == 3) {

                playSoundFromDrawable(requireActivity(), R.raw.select_sound.toString())


                getTheCombination = 2
                selectBox(image3, l, 2,2)

            } else if (l == 4) {

                playSoundFromDrawable(requireActivity(), R.raw.select_sound.toString())


                getTheCombination = 3
                selectBox(image4, l, 2,3)

            } else if (l == 5) {

                playSoundFromDrawable(requireActivity(), R.raw.select_sound.toString())


                getTheCombination = 4
                selectBox(image5, l, 2,4)

            } else if (l == 6) {


                playSoundFromDrawable(requireActivity(), R.raw.select_sound.toString())



                getTheCombination = 5
                selectBox(image6, l, 2,5)

            } else if (l == 7) {

                playSoundFromDrawable(requireActivity(), R.raw.select_sound.toString())


                getTheCombination = 6
                selectBox(image7, l, 2,6)

            } else if (l == 8) {


                playSoundFromDrawable(requireActivity(), R.raw.select_sound.toString())


                getTheCombination = 7
                selectBox(image8, l, 2,7)

            } else {


                playSoundFromDrawable(requireActivity(), R.raw.select_sound.toString())


                getTheCombination = 8
                selectBox(image9, l, 2,8)

            }
        },500)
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


            val myDialogT = Dialog(requireActivity())
            myDialogT.setContentView(R.layout.win_dialog_layout)
            // Set the background of the dialog to transparent
            myDialogT.window?.setBackgroundDrawableResource(android.R.color.transparent)
            val startNewBtn: Button = myDialogT.findViewById(R.id.startNewBtn)
            val messageTV: TextView = myDialogT.findViewById(R.id.messageTV)
            // val img_coffee_animation : ImageView = myDialog2.findViewById(R.id.img_coffee_animation)
            messageTV.text = "You won the game"
            myDialogT.setCancelable(false)
            startNewBtn.setBackgroundColor(ContextCompat.getColor(requireActivity(), R.color.color_player))


            myDialogT.show()

            playSoundFromDrawable(requireActivity(), R.raw.win_sound.toString())


            startNewBtn.setOnClickListener {


                isClickable = true




                animationFunctions(image1,true)
                animationFunctions(image2,true)
                animationFunctions(image3,true)
                animationFunctions(image4,true)
                animationFunctions(image5,true)
                animationFunctions(image6,true)
                animationFunctions(image7,true)
                animationFunctions(image8,true)
                animationFunctions(image9,true)




                restartGame()
                myDialogT.dismiss()


                playPoint++
                textPlayerPoint.text = playPoint.toString()


            }





        }else{






            if (winningCombinationForComputer.contains(6)&& winningCombinationForComputer.contains(4)&& winningCombinationForComputer.contains(2)
                ||winningCombinationForComputer.contains(0)&& winningCombinationForComputer.contains(4)&& winningCombinationForComputer.contains(8)
                ||winningCombinationForComputer.contains(2)&& winningCombinationForComputer.contains(5)&& winningCombinationForComputer.contains(8)
                ||winningCombinationForComputer.contains(1)&& winningCombinationForComputer.contains(4)&& winningCombinationForComputer.contains(7)
                ||winningCombinationForComputer.contains(0)&& winningCombinationForComputer.contains(3)&& winningCombinationForComputer.contains(6)
                ||winningCombinationForComputer.contains(6)&& winningCombinationForComputer.contains(7)&& winningCombinationForComputer.contains(8)
                ||winningCombinationForComputer.contains(3)&& winningCombinationForComputer.contains(4)&& winningCombinationForComputer.contains(5)
                ||winningCombinationForComputer.contains(0)&& winningCombinationForComputer.contains(1)&& winningCombinationForComputer!!.contains(2))


            {




                val myDialogT = Dialog(requireActivity())
                myDialogT.setContentView(R.layout.win_dialog_layout)
                // Set the background of the dialog to transparent
                myDialogT.window?.setBackgroundDrawableResource(android.R.color.transparent)
                val startNewBtn: Button = myDialogT.findViewById(R.id.startNewBtn)
                val messageTV: TextView = myDialogT.findViewById(R.id.messageTV)
                // val img_coffee_animation : ImageView = myDialog2.findViewById(R.id.img_coffee_animation)
                messageTV.text = "Opponent won the game"
                myDialogT.setCancelable(false)
                startNewBtn.setBackgroundColor(ContextCompat.getColor(requireActivity(), R.color.color_opponent))

                myDialogT.show()

                playSoundFromDrawable(requireActivity(), R.raw.win_sound.toString())



                startNewBtn.setOnClickListener {


                    isClickable = true



                    animationFunctions(image1,true)
                    animationFunctions(image2,true)
                    animationFunctions(image3,true)
                    animationFunctions(image4,true)
                    animationFunctions(image5,true)
                    animationFunctions(image6,true)
                    animationFunctions(image7,true)
                    animationFunctions(image8,true)
                    animationFunctions(image9,true)





                    restartGame()
                    myDialogT.dismiss()

                    computerPoint++
                    textComputerPoint.text = computerPoint.toString()


                }





            }else{





                // over the game if there is no box left to be selected
                if (doneBoxes.size == 9) {




                    val myDialogT = Dialog(requireActivity())
                    myDialogT.setContentView(R.layout.win_dialog_layout)
                    // Set the background of the dialog to transparent
                    myDialogT.window?.setBackgroundDrawableResource(android.R.color.transparent)
                    val startNewBtn: Button = myDialogT.findViewById(R.id.startNewBtn)
                    val messageTV: TextView = myDialogT.findViewById(R.id.messageTV)
                    // val img_coffee_animation : ImageView = myDialog2.findViewById(R.id.img_coffee_animation)
                    messageTV.text = "Draw"
                    myDialogT.setCancelable(false)

                    myDialogT.show()

                    playSoundFromDrawable(requireActivity(), R.raw.win_sound.toString())



                    startNewBtn.setOnClickListener {


                        isClickable = true





                        animationFunctions(image1,true)
                        animationFunctions(image2,true)
                        animationFunctions(image3,true)
                        animationFunctions(image4,true)
                        animationFunctions(image5,true)
                        animationFunctions(image6,true)
                        animationFunctions(image7,true)
                        animationFunctions(image8,true)
                        animationFunctions(image9,true)




                        restartGame()
                        myDialogT.dismiss()



                    }


                }else{


                    isClickable = true

                    applyPlayerTurn()


                }





            }





        }

















        if (winningCombinationForPlayer.contains(0)&& winningCombinationForPlayer.contains(1)&& winningCombinationForPlayer.contains(2)){


            animationFunctions(image1,false)


            Handler().postDelayed({

                animationFunctions(image2,false)


            },200)

            Handler().postDelayed({

                animationFunctions(image3,false)


            },300)




        }


        if (winningCombinationForPlayer.contains(3)&& winningCombinationForPlayer.contains(4)&& winningCombinationForPlayer.contains(5)){


            animationFunctions(image4,false)


            Handler().postDelayed({

                animationFunctions(image5,false)


            },200)

            Handler().postDelayed({

                animationFunctions(image6,false)


            },300)



        }


        if (winningCombinationForPlayer.contains(6)&& winningCombinationForPlayer.contains(7)&& winningCombinationForPlayer.contains(8)){


            animationFunctions(image7,false)


            Handler().postDelayed({

                animationFunctions(image8,false)


            },200)

            Handler().postDelayed({

                animationFunctions(image9,false)


            },300)





        }


        if (winningCombinationForPlayer.contains(0)&& winningCombinationForPlayer.contains(3)&& winningCombinationForPlayer.contains(6)){


            animationFunctions(image1,false)


            Handler().postDelayed({

                animationFunctions(image4,false)


            },200)

            Handler().postDelayed({

                animationFunctions(image7,false)


            },300)




        }

        if (winningCombinationForPlayer.contains(1)&& winningCombinationForPlayer.contains(4)&& winningCombinationForPlayer.contains(7)){


            animationFunctions(image2,false)


            Handler().postDelayed({

                animationFunctions(image5,false)


            },200)

            Handler().postDelayed({

                animationFunctions(image8,false)


            },300)



        }

        if (winningCombinationForPlayer.contains(2)&& winningCombinationForPlayer.contains(5)&& winningCombinationForPlayer.contains(8)){


            animationFunctions(image3,false)


            Handler().postDelayed({

                animationFunctions(image6,false)


            },200)

            Handler().postDelayed({

                animationFunctions(image9,false)


            },300)





        }


        if (winningCombinationForPlayer.contains(0)&& winningCombinationForPlayer.contains(4)&& winningCombinationForPlayer.contains(8)){


            animationFunctions(image1,false)


            Handler().postDelayed({

                animationFunctions(image5,false)


            },200)

            Handler().postDelayed({

                animationFunctions(image9,false)


            },300)




        }

        if (winningCombinationForPlayer.contains(6)&& winningCombinationForPlayer.contains(4)&& winningCombinationForPlayer.contains(2)){



            animationFunctions(image7,false)


            Handler().postDelayed({

                animationFunctions(image5,false)


            },200)

            Handler().postDelayed({

                animationFunctions(image3,false)


            },300)



        }









        if (winningCombinationForComputer.contains(0)&& winningCombinationForComputer.contains(1)&& winningCombinationForComputer.contains(2)){




            animationFunctions(image1,false)


            Handler().postDelayed({

                animationFunctions(image2,false)


            },200)

            Handler().postDelayed({

                animationFunctions(image3,false)


            },300)




        }


        if (winningCombinationForComputer.contains(3)&& winningCombinationForComputer.contains(4)&& winningCombinationForComputer.contains(5)){


            animationFunctions(image4,false)


            Handler().postDelayed({

                animationFunctions(image5,false)


            },200)

            Handler().postDelayed({

                animationFunctions(image6,false)


            },300)



        }


        if (winningCombinationForComputer.contains(6)&& winningCombinationForComputer.contains(7)&& winningCombinationForComputer.contains(8)){


            animationFunctions(image7,false)


            Handler().postDelayed({

                animationFunctions(image8,false)


            },200)

            Handler().postDelayed({

                animationFunctions(image9,false)


            },300)





        }


        if (winningCombinationForComputer.contains(0)&& winningCombinationForComputer.contains(3)&& winningCombinationForComputer.contains(6)){


            animationFunctions(image1,false)


            Handler().postDelayed({

                animationFunctions(image4,false)


            },200)

            Handler().postDelayed({

                animationFunctions(image7,false)


            },300)




        }

        if (winningCombinationForComputer.contains(1)&& winningCombinationForComputer.contains(4)&& winningCombinationForComputer.contains(7)){


            animationFunctions(image2,false)


            Handler().postDelayed({

                animationFunctions(image5,false)


            },200)

            Handler().postDelayed({

                animationFunctions(image8,false)


            },300)



        }

        if (winningCombinationForComputer.contains(2)&& winningCombinationForComputer.contains(5)&& winningCombinationForComputer.contains(8)){


            animationFunctions(image3,false)


            Handler().postDelayed({

                animationFunctions(image6,false)


            },200)

            Handler().postDelayed({

                animationFunctions(image9,false)


            },300)





        }


        if (winningCombinationForComputer.contains(0)&& winningCombinationForComputer.contains(4)&& winningCombinationForComputer.contains(8)){


            animationFunctions(image1,false)


            Handler().postDelayed({

                animationFunctions(image5,false)


            },200)

            Handler().postDelayed({

                animationFunctions(image9,false)


            },300)




        }

        if (winningCombinationForComputer.contains(6)&& winningCombinationForComputer.contains(4)&& winningCombinationForComputer.contains(2)){



            animationFunctions(image7,false)


            Handler().postDelayed({

                animationFunctions(image5,false)


            },200)

            Handler().postDelayed({

                animationFunctions(image3,false)


            },300)



        }







    }


    override fun onDestroy() {
        super.onDestroy()


        handlerGAME.removeCallbacksAndMessages(null)
        handlerGAMEwin.removeCallbacksAndMessages(null)
        handlerGAMEclickable.removeCallbacksAndMessages(null)
        mediaPlayer.release()




    }




}