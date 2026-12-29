package com.example.c39b

import junit.framework.TestCase.assertEquals
import org.junit.Test

class CalculatorUniTest {

    @Test
    fun addTest() {
        //GIVEN calculator class
        // WHEN adding two numbers
        // THEN add function should return the sum
        val calculator = Calculator()
        val result = calculator.add(5, 5)
        assertEquals(7, result)
    }
}