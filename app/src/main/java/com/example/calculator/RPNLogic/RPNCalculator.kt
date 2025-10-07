package com.example.calculator.RPNLogic

import android.graphics.Path.Op

class RPNCalculator (expression: String) {
    val answer : Double
    var tokens : MutableList<Token>
    var rpnTokens : MutableList<Token>

    init{
        tokens = parseExression(expression)
        rpnTokens = transfromToRPN(tokens)
        answer = calculate(rpnTokens)
    }

    fun parseExression(expression : String) : MutableList<Token> {
        var tokens = mutableListOf<Token>()

        var buffer = StringBuilder()

        var i : Int = 0
        while (i != expression.length){
            var symbol = expression[i]

            if (symbol.isDigit()){
                buffer.append(symbol)
            }
            else {
                if (buffer.length != 0){
                    tokens.add(TokenCreator.create(buffer.toString()))
                    buffer.clear()
                }

                tokens.add(TokenCreator.create(symbol.toString()))
            }

            i++
        }

        if (buffer.length != 0) {
            tokens.add(TokenCreator.create(buffer.toString()))
        }

        println(tokens.joinToString())
        return tokens
    }

    fun transfromToRPN(tokens : MutableList<Token>) : MutableList<Token> {
        var rpnTokens = mutableListOf<Token>()
        var opers = mutableListOf<Token>()

        for (token : Token in tokens){
            if (token is Number){
                rpnTokens.add(token)
            }
            else if (token is Parenthesis){
                if (token.isOpen){
                    opers.add(token)
                }
                else{
                    while (opers.last() !is Parenthesis){
                        rpnTokens.add(opers.last())
                        opers.removeAt(opers.lastIndex)
                    }
                    opers.removeAt(opers.lastIndex)
                }
            }
            else if (token is Operation) {
                if (opers.isNotEmpty() && opers.last() is Operation){
                    if (opers.last() as Operation >= token as Operation) {
                        rpnTokens.add(opers.last())
                        opers.removeAt(opers.lastIndex)
                        opers.add(token)
                    }
                    else {
                        opers.add(token)
                    }
                }
                else {
                    opers.add(token)
                }
            }
        }

        while (opers.count() != 0){
            rpnTokens.add(opers.last())
            opers.removeAt(opers.lastIndex)
        }

        println(rpnTokens.joinToString())
        return rpnTokens
    }

    fun calculate(rpnTokens : MutableList<Token>) : Double {
        var answer : Double = 0.0
        var numbers = mutableListOf<Double>()

        for (token in rpnTokens){
            if (token is Number){
                numbers.add(token.value)
            }
            else if (token is Operation){
                answer = token.execute(numbers[numbers.count() - 2], numbers[numbers.count() - 1])
                numbers.removeAt(numbers.lastIndex)
                numbers.removeAt(numbers.lastIndex)
                numbers.add(answer)
            }
        }

        println(answer)
        return answer
    }
}