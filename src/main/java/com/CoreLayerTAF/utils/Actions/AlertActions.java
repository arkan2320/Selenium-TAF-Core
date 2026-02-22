package com.CoreLayerTAF.utils.Actions;

import com.CoreLayerTAF.utils.WaitManger;
import org.openqa.selenium.WebDriver;

public class AlertActions {
    private  final WebDriver driver ;
    private final WaitManger waitManger;

    public AlertActions(WebDriver driver) {
        this.driver = driver;
        this.waitManger = new WaitManger(driver);
    }

    // Accept the alert
    public void acceptAlert() {
        waitManger.fluentWait().until(d -> {
            try {
                d.switchTo().alert().accept();
                return true;
            } catch (Exception e) {
                return false; //معناها مش اطلعي معناها روحي عيدي تاني
            }
        });
    }

    // dismiss the alert
    public void dismisAlert() {
        waitManger.fluentWait().until(d -> {
            try {
                d.switchTo().alert().dismiss();
                return true;
            } catch (Exception e) {
                return false;
            }
        });
    }

    // gettext the alert
    public String getTextOfAlert() {
       return waitManger.fluentWait().until(d -> {
            try {
                String txt = d.switchTo().alert().getText();
                return !txt.isEmpty() ? txt : null; //طول مانتا بترترن نل هتفضل قاعد جوا الانتل
            } catch (Exception e) {
                return null; //معناها مش اطلعي معناها روحي عيدي تاني
            }
        });
    }

    public void setAlertText(String text){
        waitManger.fluentWait().until(d -> {
            try {
                d.switchTo().alert().sendKeys(text);
                return true;
            } catch (Exception e) {
                return false;
            }
        });
    }
}
