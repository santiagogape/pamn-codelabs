package com.example.mykotlingreetingapp


fun main() {
    println(birthdayGreeting(age=21))
}

fun birthdayGreeting(name: String = "santiago", age: Int): String {
    val nameGreeting = "Happy Birthday, $name!"
    val ageGreeting = "You are now $age years old!"
    return "$nameGreeting\n$ageGreeting"
}