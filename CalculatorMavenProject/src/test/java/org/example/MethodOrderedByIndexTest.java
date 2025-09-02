package org.example;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import static org.junit.jupiter.api.Assertions.assertEquals;
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class MethodOrderedByIndexTest {
    @Order(3)
    @Test
    void A(){
        System.out.println("Running A");
        boolean x=true;

        assertEquals(true,x);
    }
    @Order(2)
    @Test
    void B(){
        System.out.println("Running B");
        boolean x=true;

        assertEquals(true,x);
    }
    @Order(4)
    @Test
    void C(){
        System.out.println("Running C");
        boolean x=true;

        assertEquals(true,x);
    }
    @Order(1)
    @Test
    void D(){
        System.out.println("Running D");
        boolean x=true;

        assertEquals(true,x);
    }
}
