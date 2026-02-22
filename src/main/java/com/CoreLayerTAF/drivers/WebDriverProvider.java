package com.CoreLayerTAF.drivers;

import org.openqa.selenium.WebDriver;
// ده مجرد "عقد" أو "اتفاق" بيقول إن أي كلاس هيطبق الانترفيس ده لازم يكون فيه فنكشن بترجع المتصفح
public interface WebDriverProvider {
    WebDriver getWebDriver();
}
