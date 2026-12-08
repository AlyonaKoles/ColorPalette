package ru.alyona.palette

import java.util.Locale

data class Shade(val id: Int, val name: String, val color: Int) {
    val hex: String
        get() = String.format(Locale.ROOT, "#%06X", color and 0xFFFFFF)
}
