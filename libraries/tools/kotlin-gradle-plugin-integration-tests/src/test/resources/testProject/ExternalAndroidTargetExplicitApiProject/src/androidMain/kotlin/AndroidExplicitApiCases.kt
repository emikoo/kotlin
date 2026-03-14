package com.jetbrains

import android.app.Activity

public actual class PlatformActualPublic {
    public actual fun platformName(): String = "android"
    val extraNumber = 1
    fun extraFunction(x: Int) = x + extraNumber
}

class PublicActivityNoTypes : Activity() {
    val counter = 0
    fun increment() = counter + 1
}
