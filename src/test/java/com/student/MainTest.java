package com.student;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void testBothPositiveNumbers() {
        int result = Main.tinhTongSoDuong(5, 3);
        assertEquals(8, result);
    }

    @Test
    public void testBothNegativeNumbers() {
        int result = Main.tinhTongSoDuong(-2, -3);
        assertEquals(-2, result);
    }

    @Test
    public void testPositiveAndNegativeNumbers() {
        int result = Main.tinhTongSoDuong(5, -2);
        assertEquals(4, result);
    }

    @Test
    public void testZeroNumbers() {
        int result = Main.tinhTongSoDuong(0, 0);
        assertEquals(-2, result);
    }
}