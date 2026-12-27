package com.cgt.testng;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Task8GroupsTest {
    @Test(groups = "smoke")
    public void loginSmokeTest() {
        Assert.assertTrue(true);
    }

    @Test(groups = "smoke")
    public void titleSmokeTest() {
        Assert.assertEquals("Wikipedia", "Wikipedia");
    }

    @Test(groups = "regression")
    public void paymentRegressionTest() {
        Assert.assertNotNull("completed");
    }
}
