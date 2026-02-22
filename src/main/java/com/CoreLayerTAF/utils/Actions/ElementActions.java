package com.CoreLayerTAF.utils.Actions;

import com.CoreLayerTAF.utils.Logs.LogsManager;
import com.CoreLayerTAF.utils.WaitManger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.io.File;

public class ElementActions {

    private final WebDriver driver;
    private WaitManger waitManger;

    public ElementActions(WebDriver driver) {
        this.driver = driver;
        this.waitManger = new WaitManger(driver);
    }

    // Clicking
    public void click(By locator) {
        waitManger.fluentWait().until(d ->{
           try{
               WebElement element = d.findElement(locator) ;
               scrollToElementJS(locator);
               element.click();
               LogsManager.info("Clicked on element: " + locator.toString());
               return true;
              }
           catch (Exception e){
               LogsManager.error("Failed to click on element: " + locator.toString() + " - " + e.getMessage());
                return false; //معناها مش اطلعي معناها روحي عيدي تاني

           }
        });

    }

    // Typing
    public void type(By locator, String text) {
        waitManger.fluentWait().until(d ->{
            try{
                WebElement element = d.findElement(locator) ;
                scrollToElementJS(locator);
                element.clear();
                element.sendKeys(text);
                    LogsManager.info("Typed in element: " + locator.toString() + " - Text: " + text);
                return true;
            }
            catch (Exception e){
                LogsManager.error("Failed to type in element: " + locator.toString() + " - " + e.getMessage());
                return false; //معناها مش اطلعي معناها روحي عيدي تاني
            }
        });


    }

    // Getting text
    public String getText(By locator) {
       return waitManger.fluentWait().until(d ->{
            try{
                WebElement element = d.findElement(locator) ;
                scrollToElementJS(locator);
                String msg = element.getText();
                    LogsManager.info("Got text from element: " + locator.toString() + " - Text: " + msg);
                return !msg.isEmpty() ? msg : null ;
            }
            catch (Exception e){
                LogsManager.error("Failed to get text from element: " + locator.toString() + " - " + e.getMessage());
                return null; //معناها مش اطلعي معناها روحي عيدي تاني
            }
        });


    }
    //find element
    public WebElement findElement(By locator){
        return  driver.findElement(locator);
    }

    //function to scroll to element using js
    public void scrollToElementJS(By locator ){

        ((JavascriptExecutor) driver).
                executeScript("""
                        arguments[0].scrollIntoView(behaviour:"auto" , block:"center" , inline:"center");""", findElement(locator));

    }

    //Upload file
    public void uploadFile(By locator , String filePath){
        String absolutePath = System.getProperty("user.dir") + File.separator + filePath;
        waitManger.fluentWait().until(d ->{
            try{
                WebElement element = d.findElement(locator) ;
                scrollToElementJS(locator);
                element.sendKeys(absolutePath);
                    LogsManager.info("Uploaded file in element: " + locator.toString() + " - File Path: " + absolutePath);
                return true;
            }
            catch (Exception e){
                LogsManager.error("Failed to upload file in element: " + locator.toString() + " - " + e.getMessage());
                return false; //معناها مش اطلعي معناها روحي عيدي تاني
            }
        });

    }
}
