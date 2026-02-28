package com.w24babbage.quickscheduler.models

import java.time.DayOfWeek
import java.time.LocalTime

data class Availability(
    val dayOfWeek: DayOfWeek,
    var startHour: Pair<Int, Int> = Pair(0, 0),
    var endHour: Pair<Int, Int> = Pair(0, 0),
    val stringRepr: String = "0"
)
