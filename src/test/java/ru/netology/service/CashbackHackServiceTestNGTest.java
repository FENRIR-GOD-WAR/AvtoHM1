package ru.netology.service;

import org.junit.Assert;
import org.junit.jupiter.api.Test;

public class CashbackHackServiceTestNGTest {

    @Test
    public void testRemain900() {
        CashbackHackService service = new CashbackHackService();
        int actual = service.remain(900);
        int expected = 100;
        Assert.assertEquals(actual, expected);
    }

    @Test
    public void testRemainZero() {
        CashbackHackService service = new CashbackHackService();
        int actual = service.remain(0);
        int expected = 1000;
        Assert.assertEquals(actual, expected);
    }

    @Test
    public void testRemain1250() {
        CashbackHackService service = new CashbackHackService();
        int actual = service.remain(1250);
        int expected = 750;
        Assert.assertEquals(actual, expected);
    }

    @Test
    public void testRemainWhenMultiple() {
        CashbackHackService service = new CashbackHackService();
        int actual = service.remain(3000);
        int expected = 0;
        Assert.assertEquals(actual, expected);
    }
}
