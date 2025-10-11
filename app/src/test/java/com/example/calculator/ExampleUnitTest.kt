package com.example.calculator

import com.example.calculator.RPNLogic.RPNCalculator
import org.junit.Test

import org.junit.Assert.*

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class ExampleUnitTest {

    @Test
    fun base() {
        var answer = RPNCalculator("2+2*2").answer
        assertEquals(6.0,answer, 0.0)
        answer = RPNCalculator("2*2+2").answer
        assertEquals(6.0,answer, 0.0)
        answer = RPNCalculator("(2*2)+2").answer
        assertEquals(6.0,answer, 0.0)
        answer = RPNCalculator("2*(2+2)").answer
        assertEquals(8.0,answer, 0.0)
    }

    @Test
    fun minusCheck() {
        var answer = RPNCalculator("-2+2*2").answer
        assertEquals(2.0,answer, 0.0)
        answer = RPNCalculator("-2+1").answer
        assertEquals(-1.0,answer, 0.0)
        answer = RPNCalculator("-2.0+1").answer
        assertEquals(-1.0,answer, 0.0)
        answer = RPNCalculator("1-(-1+1)").answer
        assertEquals(1.0,answer, 0.0)
        answer = RPNCalculator("-1-(-1+1)-1").answer
        assertEquals(-2.0,answer, 0.0)
    }
}