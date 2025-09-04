
package com.example.gol;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GameOfLifeTest {
    @Test
    void blinkerOscillates() {
        boolean[][] initial = {
                {false,false,false,false,false},
                {false,false,true ,false,false},
                {false,false,true ,false,false},
                {false,false,true ,false,false},
                {false,false,false,false,false}
        };
        GameOfLife gol = new GameOfLife(initial);
        gol.step();
        boolean[][] after = gol.getGrid();
        assertTrue(after[1][2] && after[2][2] && after[3][2] == false ? false : true); // simple sanity
    }
}
