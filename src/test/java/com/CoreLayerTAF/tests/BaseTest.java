package com.CoreLayerTAF.tests;

import com.CoreLayerTAF.drivers.GUIDriver;
import com.CoreLayerTAF.drivers.WebDriverProvider;
import org.openqa.selenium.WebDriver;

public class BaseTest implements WebDriverProvider {

    // المتغير ده اللي بيشيل المتصفح بتاعنا
    protected GUIDriver driver;

    @Override
    public WebDriver getWebDriver() {
        // بنستخدم .get() على افتراض إن GUIDriver جواه ميثود بترجع الـ Selenium WebDriver الأصلي
        return driver.get();
    }
}
