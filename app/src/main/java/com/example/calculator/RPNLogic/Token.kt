package com.example.calculator.RPNLogic

open class Token {}

class Number(private val _value : String) : Token() {

    val value : Double
        get() = _value.toDouble()

    override fun toString(): String {
        return value.toString()
    }
}

class Operation(private val _value : String) : Token() {

    private val value = _value
    private val priority : Int

    private val priorities : Map<String, Int> = mapOf<String, Int>(
        "+" to 1,
        "-" to 1,
        "*" to 2,
        "/" to 2
    )

    init{
        priority = priorities.getOrDefault(value, 1)
    }

    fun execute(firstNumber : Double, secondNumber : Double) : Double {
        return when(this.value){
            "+" -> firstNumber + secondNumber
            "-" -> firstNumber - secondNumber
            "*" -> firstNumber * secondNumber
            "/" -> firstNumber / secondNumber
            else -> throw Exception("Invalid operation")
        }
    }

    operator fun compareTo(operation: Operation) : Int {
        return this.priority - operation.priority
    }

    override fun toString(): String {
        return value
    }
}

class Parenthesis(private val _value : String) : Token() {

    private val value = _value
    var isOpen : Boolean = false

    init{
        if (value == "(")
            isOpen = true
    }

    override fun toString(): String {
        return value
    }
}