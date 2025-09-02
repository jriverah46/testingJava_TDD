package org.example;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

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
        //arrange
        Calculator calculator=new Calculator();
        int minuend=33;
        int subtrahend=10;
        int expectedResult=23;

        //act
        int result=calculator.integerSubtraction(minuend,subtrahend);

        assertEquals(expectedResult,result);

    }

    //creating parameterized tests
    @ParameterizedTest
    @MethodSource("integerSubtractionParameters")
    void integerSubtractionParameterized(int minuend,int subtrahend,int expectedResult){
        Calculator calculator=new Calculator();
        int result=calculator.integerSubtraction(minuend,subtrahend);
        assertEquals(expectedResult,result);
    }

    private static Stream<Arguments>integerSubtractionParameters(){

        return Stream.of(
                Arguments.of(1, 3, -2),
                Arguments.of(5, 2, 3),
                Arguments.of(10, 10, 0)
        );
    }

    }



