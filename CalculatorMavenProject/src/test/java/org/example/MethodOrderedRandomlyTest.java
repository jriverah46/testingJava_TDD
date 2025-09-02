package org.example;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestMethodOrder;
import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.Random.class)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class MethodOrderedRandomlyTest {

    @Test
    void A(){
        System.out.println("Running A");
        boolean x=true;

        assertEquals(true,x);
    }

    @Test
    void B(){
        System.out.println("Running B");
        boolean x=true;

        assertEquals(true,x);
    }

    @Test
    void C(){
        System.out.println("Running C");
        boolean x=true;

        assertEquals(true,x);
    }

    @Test
    void D(){
        System.out.println("Running D");
        boolean x=true;

        assertEquals(true,x);
    }
}
