package com.example.id.ac.polbeng.afriza.test_kelas

fun main() {
    var programmer: Human = object : Human {
        override fun think() {
            print("I am an example of Anonymous Inner Class ")
        }
    }
    programmer.think()
}
interface Human {
    fun think()
}