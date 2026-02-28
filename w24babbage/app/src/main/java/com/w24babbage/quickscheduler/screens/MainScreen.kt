package com.w24babbage.quickscheduler.screens

import android.annotation.SuppressLint
import android.app.AlertDialog
import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.plcoding.realmguide.MyApplication
import com.w24babbage.quickscheduler.R
import java.time.LocalDate
import com.w24babbage.quickscheduler.models.Schedule
import io.realm.kotlin.ext.query
import java.time.YearMonth
import java.time.format.DateTimeFormatter
import java.time.Month

class MainScreen: ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
                ComposeWithXML()
        }
    }
}

@SuppressLint("SetTextI18n")
@Composable
fun ComposeWithXML(){
    //val currentDate = LocalDate.of(LocalDate.now().year, Month.MARCH, 31) //test case
    val currentDate= LocalDate.now()
    val currentDayOfMonth = currentDate.dayOfMonth
    val currentMonth = currentDate.month.value
    val currentMonthAsString = currentDate.format(DateTimeFormatter.ofPattern("MMMM"))
    val currentYear = YearMonth.now().year
    val currentYearMonth = YearMonth.of(currentYear, currentMonth)
    val firstDayOfMonth = currentYearMonth.atDay(1).dayOfWeek.value

    val totalDaysInMonth = currentYearMonth.lengthOfMonth()

    val todaySchedule = MyApplication.realm
        .query<Schedule>("date == $0 && month == $1", currentDayOfMonth, currentMonth).find().firstOrNull()

    //Tomorrow Schedule Variable
    val tomorrowSchedule: Schedule?
    if(currentDayOfMonth+1 > totalDaysInMonth){
        tomorrowSchedule = MyApplication.realm
            .query<Schedule>("date == 1 && month == $0", currentMonth+1).find().firstOrNull()
    }
    else{
        tomorrowSchedule = MyApplication.realm
            .query<Schedule>("date == $0 && month == $1", currentDayOfMonth+1, currentMonth).find().firstOrNull()
    }

    //TwoDays Schedule Variable
    val twoDaysSchedule: Schedule?
    if(currentDayOfMonth+2 > totalDaysInMonth){
        twoDaysSchedule = MyApplication.realm
            .query<Schedule>("date == 2 && month == $0",  currentMonth+1).find().firstOrNull()
    }
    else if(currentDayOfMonth+1 > totalDaysInMonth){
        twoDaysSchedule = MyApplication.realm
            .query<Schedule>("date == 1 && month == $0",  currentMonth+1).find().firstOrNull()
    }
    else{
        twoDaysSchedule = MyApplication.realm
            .query<Schedule>("date == $0 && month == $1", currentDayOfMonth+2, currentMonth).find().firstOrNull()
    }


    AndroidView(
        factory = {context ->
            val view = View.inflate(context, com.w24babbage.quickscheduler.R.layout.activity_main, null)

            //Change today text
            view.findViewById<TextView>(R.id.Today).text = "${currentMonthAsString} ${currentDayOfMonth}"
            //Change Tomorrow text
            if(currentDayOfMonth+1 > totalDaysInMonth){
                view.findViewById<TextView>(R.id.Tomorrow).text = "${currentDate.plusMonths(1).format(DateTimeFormatter.ofPattern("MMMM"))} 1"
            }
            else{
                view.findViewById<TextView>(R.id.Tomorrow).text = "${currentMonthAsString} ${currentDayOfMonth+1}"
            }
            //Change Two Days text
            if(currentDayOfMonth+2 > totalDaysInMonth){
                view.findViewById<TextView>(R.id.twoDays).text = "${currentDate.plusMonths(1).format(DateTimeFormatter.ofPattern("MMMM"))} 2"
            }
            else if(currentDayOfMonth+1 > totalDaysInMonth){
                view.findViewById<TextView>(R.id.twoDays).text = "${currentDate.plusMonths(1).format(DateTimeFormatter.ofPattern("MMMM"))} 1"
            }
            else{
                view.findViewById<TextView>(R.id.twoDays).text = "$currentMonthAsString ${currentDayOfMonth+2}"
            }


            //Today
            if((firstDayOfMonth + currentDayOfMonth - 1) % 7 == 0 || (firstDayOfMonth + currentDayOfMonth - 1) % 7 == 6) {
                view.findViewById<TextView>(R.id.textViewOpenToday).text =
                    todaySchedule?.weekend1?.let{"${it.firstName} ${it.lastName.first()}."} ?: "N/A"
                view.findViewById<TextView>(R.id.textViewCloseToday).text =
                    todaySchedule?.weekend2?.let{"${it.firstName} ${it.lastName.first()}."}  ?: "N/A"
                view.findViewById<TextView>(R.id.textViewExtraToday).text =
                    todaySchedule?.extra1 ?.let{"${it.firstName} ${it.lastName.first()}."} ?: "N/A"
            }
            else{
                view.findViewById<TextView>(R.id.textViewOpenToday).text =
                    todaySchedule?.opener1?.let{"${it.firstName} ${it.lastName.first()}."}  ?: "N/A"
                view.findViewById<TextView>(R.id.textViewOpenToday2).text =
                    todaySchedule?.opener2 ?.let{"${it.firstName} ${it.lastName.first()}."}  ?: "N/A"
                view.findViewById<TextView>(R.id.textViewCloseToday).text =
                    todaySchedule?.closer1 ?.let{"${it.firstName} ${it.lastName.first()}."}  ?: "N/A"
                view.findViewById<TextView>(R.id.textViewCloseToday2).text =
                    todaySchedule?.closer2 ?.let{"${it.firstName} ${it.lastName.first()}."}  ?: "N/A"
                view.findViewById<TextView>(R.id.textViewExtraToday).text =
                    todaySchedule?.extra1 ?.let{"${it.firstName} ${it.lastName.first()}."}  ?: "N/A"
                view.findViewById<TextView>(R.id.textViewExtraToday2).text =
                    todaySchedule?.extra2 ?.let{"${it.firstName} ${it.lastName.first()}."}  ?: "N/A"
            }

            //Tomorrow
            if((firstDayOfMonth + currentDayOfMonth + 1 - 1) % 7 == 0 || (firstDayOfMonth + currentDayOfMonth + 1 - 1) % 7 == 6) {
                view.findViewById<TextView>(R.id.textViewOpenTomorrow).text =
                    tomorrowSchedule?.weekend1 ?.let{"${it.firstName} ${it.lastName.first()}."}  ?: "N/A"
                view.findViewById<TextView>(R.id.textViewCloseTomorrow).text =
                    tomorrowSchedule?.weekend2 ?.let{"${it.firstName} ${it.lastName.first()}."}  ?: "N/A"
                view.findViewById<TextView>(R.id.textViewExtraTomorrow).text =
                    tomorrowSchedule?.extra1 ?.let{"${it.firstName} ${it.lastName.first()}."}   ?: "N/A"
            }
            else{
                view.findViewById<TextView>(R.id.textViewOpenTomorrow).text =
                    tomorrowSchedule?.opener1 ?.let{"${it.firstName} ${it.lastName.first()}."}  ?: "N/A"
                view.findViewById<TextView>(R.id.textViewOpenTomorrow2).text =
                    tomorrowSchedule?.opener2 ?.let{"${it.firstName} ${it.lastName.first()}."}  ?: "N/A"
                view.findViewById<TextView>(R.id.textViewCloseTomorrow).text =
                    tomorrowSchedule?.closer1 ?.let{"${it.firstName} ${it.lastName.first()}."}  ?: "N/A"
                view.findViewById<TextView>(R.id.textViewCloseTomorrow2).text =
                    tomorrowSchedule?.closer2 ?.let{"${it.firstName} ${it.lastName.first()}."}  ?: "N/A"
                view.findViewById<TextView>(R.id.textViewExtraTomorrow).text =
                    tomorrowSchedule?.extra1 ?.let{"${it.firstName} ${it.lastName.first()}."}  ?: "N/A"
                view.findViewById<TextView>(R.id.textViewExtraTomorrow2).text =
                    tomorrowSchedule?.extra2 ?.let{"${it.firstName} ${it.lastName.first()}."}  ?: "N/A"
            }


            //TwoDays
            if((firstDayOfMonth + currentDayOfMonth + 2 - 1) % 7 == 0 || (firstDayOfMonth + currentDayOfMonth + 2 - 1) % 7 == 6) {
                view.findViewById<TextView>(R.id.textViewOpenTwoDays).text =
                    twoDaysSchedule?.weekend1 ?.let{"${it.firstName} ${it.lastName.first()}."}  ?: "N/A"
                view.findViewById<TextView>(R.id.textViewCloseTwoDays).text =
                    twoDaysSchedule?.weekend2 ?.let{"${it.firstName} ${it.lastName.first()}."}  ?: "N/A"
                view.findViewById<TextView>(R.id.textViewExtraTwoDays).text =
                    twoDaysSchedule?.extra1 ?.let{"${it.firstName} ${it.lastName.first()}."}  ?: "N/A"
            }
            else {
                view.findViewById<TextView>(R.id.textViewOpenTwoDays).text =
                    twoDaysSchedule?.opener1 ?.let{"${it.firstName} ${it.lastName.first()}."}  ?: "N/A"
                view.findViewById<TextView>(R.id.textViewOpenTwoDays2).text =
                    twoDaysSchedule?.opener2 ?.let{"${it.firstName} ${it.lastName.first()}."}  ?: "N/A"
                view.findViewById<TextView>(R.id.textViewCloseTwoDays).text =
                    twoDaysSchedule?.closer1 ?.let{"${it.firstName} ${it.lastName.first()}."}  ?: "N/A"
                view.findViewById<TextView>(R.id.textViewCloseTwoDays2).text =
                    twoDaysSchedule?.closer2 ?.let{"${it.firstName} ${it.lastName.first()}."}  ?: "N/A"
                view.findViewById<TextView>(R.id.textViewExtraTwoDays).text =
                    twoDaysSchedule?.extra1 ?.let{"${it.firstName} ${it.lastName.first()}."}  ?: "N/A"
                view.findViewById<TextView>(R.id.textViewExtraTwoDays2).text =
                    twoDaysSchedule?.extra2 ?.let{"${it.firstName} ${it.lastName.first()}."}  ?: "N/A"
            }


            //Open button
            view.findViewById<Button>(R.id.textViewOpenToday).setOnClickListener {
                val dialog = AlertDialog.Builder(context)
                val name = "name: ${todaySchedule?.opener1?.firstName?: todaySchedule?.weekend1?.firstName?: "N/A"} ${todaySchedule?.opener1?.lastName?:todaySchedule?.weekend1?.lastName?:""}" +
                        "\nphone number: ${todaySchedule?.opener1?.phoneNumber?:todaySchedule?.weekend1?.phoneNumber?:"N/A"}" +
                        "\nemail: ${todaySchedule?.opener1?.email?:todaySchedule?.weekend1?.email?:"N/A"}"+
                        "\nOpener Training: ${todaySchedule?.opener1?.opener?:todaySchedule?.weekend1?.opener?:"N/A"}" +
                        "\nCloser Training: ${todaySchedule?.opener1?.closer?:todaySchedule?.weekend1?.closer?: "N/A"}"
                dialog.apply{
                    setTitle("Info")
                    setMessage(name)
                    setNegativeButton("Exit"){negative,_ ->
                        negative.dismiss()
                    }
                }
                dialog.create()
                dialog.show()
            }
            view.findViewById<Button>(R.id.textViewOpenToday2).setOnClickListener {
                val dialog = AlertDialog.Builder(context)
                val name = "name: ${todaySchedule?.opener2?.firstName?:"N/A"} ${todaySchedule?.opener2?.lastName?:""}" +
                        "\nphone number: ${todaySchedule?.opener2?.phoneNumber?:"N/A"}" +
                        "\nemail: ${todaySchedule?.opener2?.email?:"N/A"}"+
                        "\nOpener Training: ${todaySchedule?.opener2?.opener?:"N/A"}" +
                        "\nCloser Training: ${todaySchedule?.opener2?.closer?: "N/A"}"
                dialog.apply{
                    setTitle("Info")
                    setMessage(name)
                    setNegativeButton("Exit"){negative,_ ->
                        negative.dismiss()
                    }
                }
                dialog.create()
                dialog.show()
            }
            view.findViewById<Button>(R.id.textViewOpenTomorrow).setOnClickListener {
                val dialog = AlertDialog.Builder(context)
                val name = "name: ${tomorrowSchedule?.opener1?.firstName?:tomorrowSchedule?.weekend1?.firstName?:"N/A"} ${tomorrowSchedule?.opener1?.lastName?:tomorrowSchedule?.weekend1?.lastName?:""}" +
                        "\nphone number: ${tomorrowSchedule?.opener1?.phoneNumber?:tomorrowSchedule?.weekend1?.phoneNumber?:"N/A"}" +
                        "\nemail: ${tomorrowSchedule?.opener1?.email?:tomorrowSchedule?.weekend1?.email?:"N/A"}"+
                        "\nOpener Training: ${tomorrowSchedule?.opener1?.opener?:tomorrowSchedule?.weekend1?.opener?:"N/A"}" +
                        "\nCloser Training: ${tomorrowSchedule?.opener1?.closer?:tomorrowSchedule?.weekend1?.closer?: "N/A"}"
                dialog.apply{
                    setTitle("Info")
                    setMessage(name)
                    setNegativeButton("Exit"){negative,_ ->
                        negative.dismiss()
                    }
                }
                dialog.create()
                dialog.show()
            }
            view.findViewById<Button>(R.id.textViewOpenTomorrow2).setOnClickListener {
                val dialog = AlertDialog.Builder(context)
                val name = "name: ${tomorrowSchedule?.opener2?.firstName?:"N/A"} ${tomorrowSchedule?.opener2?.lastName?:""}" +
                        "\nphone number: ${tomorrowSchedule?.opener2?.phoneNumber?:"N/A"}" +
                        "\nemail: ${tomorrowSchedule?.opener2?.email?:"N/A"}"+
                        "\nOpener Training: ${tomorrowSchedule?.opener2?.opener?:"N/A"}" +
                        "\nCloser Training: ${tomorrowSchedule?.opener2?.closer?: "N/A"}"
                dialog.apply{
                    setTitle("Info")
                    setMessage(name)
                    setNegativeButton("Exit"){negative,_ ->
                        negative.dismiss()
                    }
                }
                dialog.create()
                dialog.show()
            }
            view.findViewById<Button>(R.id.textViewOpenTwoDays).setOnClickListener {
                val dialog = AlertDialog.Builder(context)
                val name = "name: ${twoDaysSchedule?.opener1?.firstName?:twoDaysSchedule?.weekend1?.firstName?:"N/A"} ${twoDaysSchedule?.opener1?.lastName?:twoDaysSchedule?.weekend1?.lastName?:""}" +
                        "\nphone number: ${twoDaysSchedule?.opener1?.phoneNumber?:twoDaysSchedule?.weekend1?.phoneNumber?:"N/A"}" +
                        "\nemail: ${twoDaysSchedule?.opener1?.email?:twoDaysSchedule?.weekend1?.email?:"N/A"}"+
                        "\nOpener Training: ${twoDaysSchedule?.opener1?.opener?:twoDaysSchedule?.weekend1?.opener?:"N/A"}" +
                        "\nCloser Training: ${twoDaysSchedule?.opener1?.closer?:twoDaysSchedule?.weekend1?.closer?: "N/A"}"
                dialog.apply{
                    setTitle("Info")
                    setMessage(name)
                    setNegativeButton("Exit"){negative,_ ->
                        negative.dismiss()
                    }
                }
                dialog.create()
                dialog.show()
            }
            view.findViewById<Button>(R.id.textViewOpenTwoDays2).setOnClickListener {
                val dialog = AlertDialog.Builder(context)
                val name = "name: ${twoDaysSchedule?.opener2?.firstName?:"N/A"} ${twoDaysSchedule?.opener2?.lastName?:""}" +
                        "\nphone number: ${twoDaysSchedule?.opener2?.phoneNumber?:"N/A"}" +
                        "\nemail: ${twoDaysSchedule?.opener2?.email?:"N/A"}"+
                        "\nOpener Training: ${twoDaysSchedule?.opener2?.opener?:"N/A"}" +
                        "\nCloser Training: ${twoDaysSchedule?.opener2?.closer?: "N/A"}"
                dialog.apply{
                    setTitle("Info")
                    setMessage(name)
                    setNegativeButton("Exit"){negative,_ ->
                        negative.dismiss()
                    }
                }
                dialog.create()
                dialog.show()
            }
            //Close Button
            view.findViewById<Button>(R.id.textViewCloseToday).setOnClickListener {
                val dialog = AlertDialog.Builder(context)
                val name = "name: ${todaySchedule?.closer1?.firstName?:todaySchedule?.weekend2?.firstName?:"N/A"} ${todaySchedule?.closer1?.lastName?:todaySchedule?.weekend2?.lastName?:""}" +
                        "\nphone number: ${todaySchedule?.closer1?.phoneNumber?:todaySchedule?.weekend2?.phoneNumber?:"N/A"}" +
                        "\nemail: ${todaySchedule?.closer1?.email?:todaySchedule?.weekend2?.email?:"N/A"}"+
                        "\nOpener Training: ${todaySchedule?.closer1?.opener?:todaySchedule?.weekend2?.opener?:"N/A"}" +
                        "\nCloser Training: ${todaySchedule?.closer1?.closer?:todaySchedule?.weekend2?.closer?: "N/A"}"
                dialog.apply{
                    setTitle("Info")
                    setMessage(name)
                    setNegativeButton("Exit"){negative,_ ->
                        negative.dismiss()
                    }
                }
                dialog.create()
                dialog.show()
            }
            view.findViewById<Button>(R.id.textViewCloseToday2).setOnClickListener {
                val dialog = AlertDialog.Builder(context)
                val name = "name: ${todaySchedule?.closer2?.firstName?:"N/A"} ${todaySchedule?.closer2?.lastName?:""}" +
                        "\nphone number: ${todaySchedule?.closer2?.phoneNumber?:"N/A"}" +
                        "\nemail: ${todaySchedule?.closer2?.email?:"N/A"}"+
                        "\nOpener Training: ${todaySchedule?.closer2?.opener?:"N/A"}" +
                        "\nCloser Training: ${todaySchedule?.closer2?.closer?: "N/A"}"
                dialog.apply{
                    setTitle("Info")
                    setMessage(name)
                    setNegativeButton("Exit"){negative,_ ->
                        negative.dismiss()
                    }
                }
                dialog.create()
                dialog.show()
            }
            view.findViewById<Button>(R.id.textViewCloseTomorrow).setOnClickListener {
                val dialog = AlertDialog.Builder(context)
                val name = "name: ${tomorrowSchedule?.closer1?.firstName?:tomorrowSchedule?.weekend2?.firstName?:"N/A"} ${tomorrowSchedule?.closer1?.lastName?:tomorrowSchedule?.weekend2?.lastName?:""}" +
                        "\nphone number: ${tomorrowSchedule?.closer1?.phoneNumber?:tomorrowSchedule?.weekend2?.phoneNumber?:"N/A"}" +
                        "\nemail: ${tomorrowSchedule?.closer1?.email?:tomorrowSchedule?.weekend2?.email?:"N/A"}"+
                        "\nOpener Training: ${tomorrowSchedule?.closer1?.opener?:tomorrowSchedule?.weekend2?.opener?:"N/A"}" +
                        "\nCloser Training: ${tomorrowSchedule?.closer1?.closer?:tomorrowSchedule?.weekend2?.closer?: "N/A"}"
                dialog.apply{
                    setTitle("Info")
                    setMessage(name)
                    setNegativeButton("Exit"){negative,_ ->
                        negative.dismiss()
                    }
                }
                dialog.create()
                dialog.show()
            }
            view.findViewById<Button>(R.id.textViewCloseTomorrow2).setOnClickListener {
                val dialog = AlertDialog.Builder(context)
                val name = "name: ${tomorrowSchedule?.closer2?.firstName?:"N/A"} ${tomorrowSchedule?.closer2?.lastName?:""}" +
                        "\nphone number: ${tomorrowSchedule?.closer2?.phoneNumber?:"N/A"}" +
                        "\nemail: ${tomorrowSchedule?.closer2?.email?:"N/A"}"+
                        "\nOpener Training: ${tomorrowSchedule?.closer2?.opener?:"N/A"}" +
                        "\nCloser Training: ${tomorrowSchedule?.closer2?.closer?: "N/A"}"
                dialog.apply{
                    setTitle("Info")
                    setMessage(name)
                    setNegativeButton("Exit"){negative,_ ->
                        negative.dismiss()
                    }
                }
                dialog.create()
                dialog.show()
            }
            view.findViewById<Button>(R.id.textViewCloseTwoDays).setOnClickListener {
                val dialog = AlertDialog.Builder(context)
                val name = "name: ${twoDaysSchedule?.closer1?.firstName?:twoDaysSchedule?.weekend2?.firstName?:"N/A"} ${twoDaysSchedule?.closer1?.lastName?:twoDaysSchedule?.weekend2?.lastName?:""}" +
                        "\nphone number: ${twoDaysSchedule?.closer1?.phoneNumber?:twoDaysSchedule?.weekend2?.phoneNumber?:"N/A"}" +
                        "\nemail: ${twoDaysSchedule?.closer1?.email?:twoDaysSchedule?.weekend2?.email?:"N/A"}" +
                        "\nOpener Training: ${twoDaysSchedule?.closer1?.opener?:twoDaysSchedule?.weekend2?.opener?:"N/A"}" +
                        "\nCloser Training: ${twoDaysSchedule?.closer1?.closer?:twoDaysSchedule?.weekend2?.closer?: "N/A"}"
                dialog.apply{
                    setTitle("Info")
                    setMessage(name)
                    setNegativeButton("Exit"){negative,_ ->
                        negative.dismiss()
                    }
                }
                dialog.create()
                dialog.show()
            }
            view.findViewById<Button>(R.id.textViewCloseTwoDays2).setOnClickListener {
                val dialog = AlertDialog.Builder(context)
                val name = "name: ${twoDaysSchedule?.closer2?.firstName?:"N/A"} ${twoDaysSchedule?.closer2?.lastName?:""}" +
                        "\nphone number: ${twoDaysSchedule?.closer2?.phoneNumber?:"N/A"}" +
                        "\nemail: ${twoDaysSchedule?.closer2?.email?:"N/A"}" +
                        "\nOpener Training: ${twoDaysSchedule?.closer2?.opener?:"N/A"}" +
                        "\nCloser Training: ${twoDaysSchedule?.closer2?.closer?: "N/A"}"
                dialog.apply{
                    setTitle("Info")
                    setMessage(name)
                    setNegativeButton("Exit"){negative,_ ->
                        negative.dismiss()
                    }
                }
                dialog.create()
                dialog.show()
            }
            //Extra Button
            view.findViewById<Button>(R.id.textViewExtraToday).setOnClickListener {
                val dialog = AlertDialog.Builder(context)
                val name = "name: ${todaySchedule?.extra1?.firstName?:"N/A"} ${todaySchedule?.extra1?.lastName?:""}" +
                        "\nphone number: ${todaySchedule?.extra1?.phoneNumber?:"N/A"}" +
                        "\nemail: ${todaySchedule?.extra1?.email?:"N/A"}" +
                        "\nOpener Training: ${todaySchedule?.extra1?.opener?:"N/A"}" +
                        "\nCloser Training: ${todaySchedule?.extra1?.closer?: "N/A"}"
                dialog.apply{
                    setTitle("Info")
                    setMessage(name)
                    setNegativeButton("Exit"){negative,_ ->
                        negative.dismiss()
                    }
                }
                dialog.create()
                dialog.show()
            }
            view.findViewById<Button>(R.id.textViewExtraToday2).setOnClickListener {
                val dialog = AlertDialog.Builder(context)
                val name = "name: ${todaySchedule?.extra2?.firstName?:"N/A"} ${todaySchedule?.extra2?.lastName?:""}" +
                        "\nphone number: ${todaySchedule?.extra2?.phoneNumber?:"N/A"}" +
                        "\nemail: ${todaySchedule?.extra2?.email?:"N/A"}" +
                        "\nOpener Training: ${todaySchedule?.extra2?.opener?:"N/A"}" +
                        "\nCloser Training: ${todaySchedule?.extra2?.closer?: "N/A"}"
                dialog.apply{
                    setTitle("Info")
                    setMessage(name)
                    setNegativeButton("Exit"){negative,_ ->
                        negative.dismiss()
                    }
                }
                dialog.create()
                dialog.show()
            }
            view.findViewById<Button>(R.id.textViewExtraTomorrow).setOnClickListener {
                val dialog = AlertDialog.Builder(context)
                val name = "name: ${tomorrowSchedule?.extra1?.firstName?:"N/A"} ${tomorrowSchedule?.extra1?.lastName?:""}" +
                        "\nphone number: ${tomorrowSchedule?.extra1?.phoneNumber?:"N/A"}" +
                        "\nemail: ${tomorrowSchedule?.extra1?.email?:"N/A"}"+
                        "\nOpener Training: ${tomorrowSchedule?.extra1?.opener?:"N/A"}" +
                        "\nCloser Training: ${tomorrowSchedule?.extra1?.closer?: "N/A"}"
                dialog.apply{
                    setTitle("Info")
                    setMessage(name)
                    setNegativeButton("Exit"){negative,_ ->
                        negative.dismiss()
                    }
                }
                dialog.create()
                dialog.show()
            }
            view.findViewById<Button>(R.id.textViewExtraTomorrow2).setOnClickListener {
                val dialog = AlertDialog.Builder(context)
                val name = "name: ${tomorrowSchedule?.extra2?.firstName?:"N/A"} ${tomorrowSchedule?.extra2?.lastName?:""}" +
                        "\nphone number: ${tomorrowSchedule?.extra2?.phoneNumber?:"N/A"}" +
                        "\nemail: ${tomorrowSchedule?.extra2?.email?:"N/A"}"+
                        "\nOpener Training: ${tomorrowSchedule?.extra2?.opener?:"N/A"}" +
                        "\nCloser Training: ${tomorrowSchedule?.extra2?.closer?: "N/A"}"
                dialog.apply{
                    setTitle("Info")
                    setMessage(name)
                    setNegativeButton("Exit"){negative,_ ->
                        negative.dismiss()
                    }
                }
                dialog.create()
                dialog.show()
            }
            view.findViewById<Button>(R.id.textViewExtraTwoDays).setOnClickListener {
                val dialog = AlertDialog.Builder(context)
                val name = "name: ${twoDaysSchedule?.extra1?.firstName?:"N/A"} ${twoDaysSchedule?.extra1?.lastName?:""}" +
                        "\nphone number: ${twoDaysSchedule?.extra1?.phoneNumber?:"N/A"}" +
                        "\nemail: ${twoDaysSchedule?.extra1?.email?:"N/A"}"+
                        "\nOpener Training: ${twoDaysSchedule?.extra1?.opener?:"N/A"}" +
                        "\nCloser Training: ${twoDaysSchedule?.extra1?.closer?: "N/A"}"
                dialog.apply{
                    setTitle("Info")
                    setMessage(name)
                    setNegativeButton("Exit"){negative,_ ->
                        negative.dismiss()
                    }
                }
                dialog.create()
                dialog.show()
            }
            view.findViewById<Button>(R.id.textViewExtraTwoDays2).setOnClickListener {
                val dialog = AlertDialog.Builder(context)
                val name = "name: ${twoDaysSchedule?.extra2?.firstName?:"N/A"} ${twoDaysSchedule?.extra2?.lastName?:""}" +
                        "\nphone number: ${twoDaysSchedule?.extra2?.phoneNumber?:"N/A"}" +
                        "\nemail: ${twoDaysSchedule?.extra2?.email?:"N/A"}"+
                        "\nOpener Training: ${twoDaysSchedule?.extra2?.opener?:"N/A"}" +
                        "\nCloser Training: ${twoDaysSchedule?.extra2?.closer?: "N/A"}"
                dialog.apply{
                    setTitle("Info")
                    setMessage(name)
                    setNegativeButton("Exit"){negative,_ ->
                        negative.dismiss()
                    }
                }
                dialog.create()
                dialog.show()
            }


            view
        },
        modifier = Modifier.fillMaxSize(),
    )
}


@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Surface(color = Color.White) {
        Text(
            text = "$name",
            modifier = Modifier
                .padding(10.dp)

        )
    }
}
@Preview(showBackground = true)

@Composable
fun MainScreenPreview() {
        ComposeWithXML()
}

