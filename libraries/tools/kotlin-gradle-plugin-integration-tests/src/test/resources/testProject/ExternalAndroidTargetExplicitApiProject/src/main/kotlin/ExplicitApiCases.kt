package com.jetbrains

class PublicCommonDeclarationNoTypes {
    val greeting = "Hello"
    fun greetPerson(name: String) = "$greeting, $name!"
}

public expect class PlatformActualPublic {
    public fun platformName(): String
}
