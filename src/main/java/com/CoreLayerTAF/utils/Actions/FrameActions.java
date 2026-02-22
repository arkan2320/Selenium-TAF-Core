package com.CoreLayerTAF.utils.Actions;

import com.CoreLayerTAF.utils.WaitManger;
import org.openqa.selenium.WebDriver;

public class FrameActions {

    private final WebDriver driver ;
    private final WaitManger waitManger;
    public FrameActions(WebDriver driver ){
        this.driver = driver ;
        this.waitManger = new WaitManger(driver);

    }

    // switch to frame by index
    public void switchToFrameByIndex(int index){
        waitManger.fluentWait().until(d -> {
            try {
                d.switchTo().frame(index);
                return true;
            } catch (Exception e) {
                return false;
            }
        });
    }

    // switch to frame by name or id
    public void switchToFrameByNameOrId(String nameOrId){
        waitManger.fluentWait().until(d -> {
            try {
                d.switchTo().frame(nameOrId);
                return true;
            } catch (Exception e) {
                return false;
            }
        });
    }

    // switch to frame by WebElement
    public void switchToFrameByWebElement(org.openqa.selenium.By locator){
        waitManger.fluentWait().until(d -> {
            try {
                org.openqa.selenium.WebElement frameElement = d.findElement(locator);
                d.switchTo().frame(frameElement);
                return true;
            } catch (Exception e) {
                return false;
            }
        });
    }

    // switch back to default content
    public void switchToDefaultContent(){
        waitManger.fluentWait().until(d -> {
            try {
                d.switchTo().defaultContent();
                return true;
            } catch (Exception e) {
                return false;
            }
        });
    }
}
