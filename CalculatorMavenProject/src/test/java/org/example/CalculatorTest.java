package org.example;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {
    @BeforeAll
    static void setup(){
        System.out.println("this method is used to execute before every test method");
    }

    @AfterAll
    static void cleanup(){
        System.out.println("this method is used to execute after every test method");

    }
    @BeforeEach
    void beforeEach(){
        System.out.println("this method is executed before each test method");
    }
    @AfterEach
    void afterEach(){
        System.out.println("this method is executed after each test method");
    }
    @Test
    void testIntegerDivision_WhenTenIsDividedByFive_ShouldReturn2() {
        Calculator calculator=new Calculator();
        int result=calculator.integerDivision(10,5);
        assertEquals(2,result);
    }
    @Test
    void integerSubtraction(){
        Calculator calculator=new Calculator();
        int result=calculator.integerSubtraction(10,3);
        assertEquals(7,result);

    }


}