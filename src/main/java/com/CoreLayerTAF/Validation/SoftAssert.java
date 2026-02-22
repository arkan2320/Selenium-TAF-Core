package com.CoreLayerTAF.Validation;

import com.CoreLayerTAF.utils.Logs.LogsManager;
import org.openqa.selenium.WebDriver;

public class SoftAssert extends  BaseAssertion {

  private static org.testng.asserts.SoftAssert softAssert = new org.testng.asserts.SoftAssert() ;
  private static boolean used = false ;

    public SoftAssert(WebDriver driver) {
        super(driver);
    }

    @Override
    protected void assertTrue(boolean codition, String msg) {
        used = true ;
      softAssert.assertTrue(codition , msg);
    }

    @Override
    protected void assertFalse(boolean codition, String msg) {
        used = true ;
        softAssert.assertFalse(codition , msg);

    }

    @Override
    protected void assertEquals(String actual, String Expected, String msg) {
        used = true ;
       softAssert.assertEquals(actual , Expected , msg);
    }

    public static void assertAll() {
        if(!used) return;
        try {
            softAssert.assertAll();
        }
        catch (AssertionError e) {
            // بنسجل الخطأ في اللوج بتاعنا قبل ما التست يضرب
            LogsManager.error("Assertion failed: " + e.getMessage());
            // بنرمي الخطأ تاني عشان التست يبان إنه Fail مش Pass
            throw e;
        }
        finally {
            // أهم سطر: بنعمل ريسيت للـ Object عشان التست اللي بعده يبدأ على نضافة
            softAssert = new org.testng.asserts.SoftAssert();
        }
    }
}
