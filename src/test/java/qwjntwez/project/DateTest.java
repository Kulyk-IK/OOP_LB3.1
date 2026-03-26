package qwjntwez.project;

import org.junit.Test;

import static org.junit.Assert.assertEquals;


public class DateTest {
    @Test
    public void testIncrementNDays_largeIncrement() {
        Date date = new Date(1, 1, 2024);
        date.incrementNDays(62);
        // 62 days from Jan 1 = day 1 of month 3 (with 31-day months)
        assertEquals("01.03.2024", date.toString());
    }

    @Test
    public void testIncrementNDays_zero() {
        Date date = new Date(10, 5, 2024);
        date.incrementNDays(0);
        assertEquals("10.05.2024", date.toString());
    }

}