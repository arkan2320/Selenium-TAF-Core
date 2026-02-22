package com.CoreLayerTAF.Validation;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class HardAssert extends BaseAssertion {


    public HardAssert(WebDriver driver) {
        super(driver);
    }

    @Override
    protected void assertTrue(boolean codition, String msg) {
        Assert.assertTrue(codition,msg);
    }

    @Override
    protected void assertFalse(boolean codition, String msg) {
       Assert.assertFalse(codition,msg);
    }

    @Override
    protected void assertEquals(String actual, String Expected, String msg) {
        Assert.assertEquals(actual,Expected ,msg);
    }
}
