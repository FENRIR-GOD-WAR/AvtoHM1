package ru.netology.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CashbackHackServiceJUnit4Test {

    @Test
    public void shouldReturn100WhenAmount900() {
        CashbackHackService service = new CashbackHackService();
        int actual = service.remain(900);
        int expected =100;

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldReturn1000WhenZero() {
        CashbackHackService service = new CashbackHackService();
        int actual = service.remain(0);
        int expected = 1000;

        Assertions.assertEquals(expected,actual);
    }

    @Test
    public void shouldReturn750When1250() {
        CashbackHackService service = new CashbackHackService();
        int actual = service.remain(1250);
        int expected = 750;

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void ShouldReturnZeroWhenAmountMultiplerOfBoundary() {
        CashbackHackService service = new CashbackHackService();
        int actual = service.remain(1000);
        int expected =0;

        Assertions.assertEquals(expected,actual);
    }
}
