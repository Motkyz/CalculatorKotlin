package com.example.calculator.RPNLogic

class RPNCalculator (expression: String) {
    private val _answer : Double
    val answer : Double
        get() = _answer
    private var tokens : MutableList<Token>
    private var rpnTokens : MutableList<Token>

    init{
        tokens = parseExpression(expression)
        rpnTokens = transformToRPN(tokens)
        _answer = calculate(rpnTokens)
    }

    private fun parseExpression(expression : String) : MutableList<Token> {
        val tokens = mutableListOf<Token>()
        val buffer = StringBuilder()
        var prevSymbol = ' '

        for (symbol in expression) {
            if (symbol.isDigit() || symbol == '.') {
                buffer.append(symbol)
            }
            else if (symbol == '-' && !(prevSymbol.isDigit() || prevSymbol == ')')) {
                if (buffer.isNotEmpty() )
                {
                    tokens.add(TokenCreator.create(buffer.toString()))
                    buffer.clear()
                    buffer.append(symbol)
                }
                else  {
                    buffer.append(symbol)
                }
            }
            else {
                if (buffer.isNotEmpty()){
                    tokens.add(TokenCreator.create(buffer.toString()))
                    buffer.clear()
                }

                tokens.add(TokenCreator.create(symbol.toString()))
            }

            prevSymbol = symbol
        }

        if (buffer.isNotEmpty()) {
            tokens.add(TokenCreator.create(buffer.toString()))
        }

        println("Parsed expression: ${tokens.joinToString()}")
        return tokens
    }

    private fun transformToRPN(tokens : MutableList<Token>) : MutableList<Token> {
        val rpnTokens = mutableListOf<Token>()
        val opers = mutableListOf<Token>()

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
                    if (opers.last() as Operation >= token) {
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

        while (opers.isNotEmpty()){
            rpnTokens.add(opers.last())
            opers.removeAt(opers.lastIndex)
        }

        println("Tokens in rpn: ${rpnTokens.joinToString()}")
        return rpnTokens
    }

    private fun calculate(rpnTokens : MutableList<Token>) : Double {
        var answer = 0.0
        val numbers = mutableListOf<Double>()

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

        println("Answer: ${answer}")
        return answer
    }
}