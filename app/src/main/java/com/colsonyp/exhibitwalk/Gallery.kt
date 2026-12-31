package com.colsonyp.exhibitwalk

import kotlin.math.cos
import kotlin.math.sin

/** Where an exhibit stands on the floor, in metres from the visitor, and how far it turns to face them. */
data class Place(val x: Float, val z: Float, val yawDegrees: Float)

/** Puts [count] exhibits on an arc in front of the visitor, all the same distance away. */
fun arc(count: Int, radius: Float = 2f, stepDegrees: Float = 32f): List<Place> =
    List(count) { index ->
        val degrees = (index - (count - 1) / 2f) * stepDegrees
        val radians = Math.toRadians(degrees.toDouble())
        Place(
            x = (radius * sin(radians)).toFloat(),
            z = (-radius * cos(radians)).toFloat(),
            yawDegrees = -degrees,
        )
    }
