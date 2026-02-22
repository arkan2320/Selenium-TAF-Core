package com.CoreLayerTAF.utils.Actions;

import com.CoreLayerTAF.utils.Logs.LogsManager;
import org.openqa.selenium.WebDriver;

public class BrowserActions {

    private final WebDriver driver;

    public BrowserActions(WebDriver driver) {
        this.driver = driver;
    }

    //maximize the browser
    public void maximizeBrowser() {
        driver.manage().window().maximize();
    }

    //get the current URL
    public String getCurrentURL() {
        String currentURL = driver.getCurrentUrl();
        LogsManager.info("Current URL: " + currentURL);
        return currentURL;

    }

    //navigate to a specific URL
    public void navigateToURL(String url) {
        driver.navigate().to(url);
        LogsManager.info("Navigated to URL: " + url);

    }

    // close the browser
    public void closeCurrentTab() {
        driver.close();
    }

}