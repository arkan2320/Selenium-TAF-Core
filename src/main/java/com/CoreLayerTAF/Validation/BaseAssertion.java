package com.CoreLayerTAF.Validation;

import com.CoreLayerTAF.utils.Actions.ElementActions;
import com.CoreLayerTAF.utils.WaitManger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public abstract class  BaseAssertion {
  protected final WebDriver driver ;
  protected final WaitManger waitManger ;
  protected final ElementActions elementAction ;


    public BaseAssertion(WebDriver driver) {
        this.driver = driver;
        this.waitManger = new WaitManger(driver);
        this.elementAction = new ElementActions(driver);
    }

    protected abstract void assertTrue(boolean codition , String msg);
    protected abstract void assertFalse(boolean codition , String msg);
    protected abstract void assertEquals(String actual , String Expected , String msg);


    // 1. دالة المقارنة العادية (Wrapper)
    // وظيفتها: بتنادي على assertEquals الـ Abstract اللي فوق
    protected void Equals(String actual, String expected, String message) {
        assertEquals(actual, expected, message);
    }

    // 2. دالة التأكد من رؤية العنصر (Smart Visibility Check)
    protected void isElementVisible(By locator) {

        // بنستخدم Fluent Wait عشان نستنى العنصر بذكاء
        // الجملة دي معناها: "حاول تلاقي العنصر.. لو لقيته رجع true، لو ملقتهوش رجع false"
        boolean flag = waitManger.fluentWait().until(driver1 -> {
            try {
                driver1.findElement(locator).isDisplayed();
                return true; // العنصر موجود وظاهر
            } catch (Exception e) {
                return false; // حصل مشكلة أو العنصر مش موجود
            }
        });

        // في الآخر بنعمل Assert إن النتيجة (flag) طلعت true
        assertTrue(flag, "Element is not visible: " + locator.toString());
    }

    protected void assertPageUrl(String expectedUrl) {
        String actualUrl = driver.getCurrentUrl();
        assertEquals(actualUrl, expectedUrl, "URL does not match. Expected: " + expectedUrl + ", Actual: " + actualUrl);
    }

    protected void assertPageTitle(String expectedTitle) {
        String actualTitle = driver.getTitle();
        assertEquals(actualTitle, expectedTitle, "Title does not match. Expected: " + expectedTitle + ", Actual: " + actualTitle);
    }


}
