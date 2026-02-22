package com.CoreLayerTAF.Media;

import com.CoreLayerTAF.utils.Logs.LogsManager;
import com.CoreLayerTAF.utils.Reports.AllureAttachmentManager;
import com.CoreLayerTAF.utils.TimeManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;

public class ScreenshotsManager {
    public static final String SCREENSHOTS_PATH = "Test-Output/ScreenShots";

    public static void takeFullPageScreenshot(WebDriver driver, String screenshotName) {
        try {
            File screenshotSrc = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            File screenshotFile = new File(SCREENSHOTS_PATH + screenshotName + "-" + TimeManager.getTimestamp() + ".png");
            FileUtils.copyFile(screenshotSrc, screenshotFile);
            AllureAttachmentManager.attachScreenshot(screenshotName , screenshotFile.getAbsolutePath());

            LogsManager.info("Capturing Screenshot Succeeded");
        } catch (Exception e) {
            LogsManager.error("Failed to Capture Screenshot " + e.getMessage());
        }
    }

    // take screenshot of a specific element
    public static void takeElementScreenshot(WebDriver driver, By elementSelector) {
        try {
            // 1. بنجيب اسم العنصر عشان نسمي بيه الصورة
            String ariaName = driver.findElement(elementSelector).getAccessibleName();

            // 2. بنصور العنصر نفسه بس (Selenium 4 Feature)
            File screenshotSrc = driver.findElement(elementSelector).getScreenshotAs(OutputType.FILE);

            // 3. بنحفظ الملف بالاسم والوقت
            File screenshotFile = new File(SCREENSHOTS_PATH + ariaName + "-" + TimeManager.getTimestamp() + ".png");
            FileUtils.copyFile(screenshotSrc, screenshotFile);

            LogsManager.info("Capturing Element Screenshot Succeeded");

        } catch (Exception e) {
            LogsManager.error("Failed to Capture Element Screenshot " + e.getMessage());
        }
    }


}
