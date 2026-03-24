package edu.sandiego.comp305;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ClassTest {

    @Test
    public void getStartingFloorIsCorrect(){

        Call call = new Call(1,5);
        assertEquals(1, call.getStartFloor());
    }

    @Test
    public void getEndFloorIsCorrect(){

        Call call = new Call(1,5);
        assertEquals(5, call.getEndFloor());
    }
}
