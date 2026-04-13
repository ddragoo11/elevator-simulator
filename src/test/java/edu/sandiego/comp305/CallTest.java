package edu.sandiego.comp305;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CallTest {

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

    @Test
    public void getDirectionIsUp(){

        Call call = new Call(1,5);
        assertEquals("up", call.getDirection());
    }

    @Test
    public void getDirectionIsDown(){

        Call call = new Call(5,1);
        assertEquals("down", call.getDirection());
    }
}
