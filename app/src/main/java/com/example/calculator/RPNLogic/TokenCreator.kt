package com.example.calculator.RPNLogic

class TokenCreator {

    companion object {
        fun create(str : String): Token {
            if (str.last().isDigit()){
                return Number(str)
            }
            else if (str == "(" || str == ")") {
                return Parenthesis(str)
            }

            return Operation(str)
        }
    }
}