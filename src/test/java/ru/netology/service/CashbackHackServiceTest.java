package ru.netology.service;


import org.testng.Assert;
import org.testng.annotations.Test;

public class CashbackHackServiceTest {

    @Test
    public void shouldReturnZeroIfBoundary() {

        CashbackHackService service = new CashbackHackService();

        int amount = 1_000;

        int actual = service.remain(amount);
        int expected = 0;

        Assert.assertEquals(actual, expected);
    }

    @Test
    public void shouldReturnOneIfOneLessThanBoundary() {

        CashbackHackService service = new CashbackHackService();

        int amount = 999;

        int actual = service.remain(amount);
        int expected = 1;

        Assert.assertEquals(actual, expected);
    }

    @Test
    public void shouldReturnBoundaryMinusOneIfBoundaryPlusOne() {

        CashbackHackService service = new CashbackHackService();

        int amount = 1_001;

        int actual = service.remain(amount);
        int expected = 999;

        Assert.assertEquals(actual, expected);
    }

    @Test
    public void shouldThrowExceptionIfNegativeAmount() {

        CashbackHackService service = new CashbackHackService();

        int amount = -1;

        Assert.assertThrows(IllegalArgumentException.class, () -> service.remain(amount));

    }

    @Test
    public void shouldThrowExceptionIfZero() {

        CashbackHackService service = new CashbackHackService();

        int amount = 0;

        Assert.assertThrows(IllegalArgumentException.class, () -> service.remain(amount));

    }

    @Test
    public void shouldReturnBoundaryMinusOne() {

        CashbackHackService service = new CashbackHackService();

        int amount = 1;

        int actual = service.remain(amount);
        int expected = 999;

        Assert.assertEquals(actual, expected);
    }



}
