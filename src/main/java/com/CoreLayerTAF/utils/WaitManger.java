package com.CoreLayerTAF.utils;

import com.CoreLayerTAF.utils.dataReader.PropertyReader;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.FluentWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class WaitManger {

    // 1. هنا بنعرف متغير يشيل الدرايفر (السواق) عشان نستخدمه جوه الكلاس
    private WebDriver driver;

    // 2. الكونستركتور: ده أول حاجة بتشتغل لما تنادي الكلاس
    // وظيفته: يستلم الدرايفر من التست ويسلمه للمتغير اللي فوق
    public WaitManger(WebDriver driver) {
        this.driver = driver;
    }


    // 3. دي الميثود "البرنس" اللي بتعمل الانتظار الذكي (Fluent Wait)
    public FluentWait<WebDriver> fluentWait() {
        return new FluentWait<>(driver)
                // أقصى وقت هنستناه هو 10 ثواني.. لو العنصر مجاش بعدهم اضرب Error
                .withTimeout(Duration.ofSeconds(Long.parseLong(PropertyReader.getProperty("Default-Wait"))))
                // كل 100 مللي ثانية (عشر ثانية) روح بص شوف العنصر ظهر ولا لسه
                // (عشان لو ظهر بدري منضيعش وقت ونكمل علطول)
                .pollingEvery(Duration.ofMillis(100))
                // لو قابلت أي مشكلة من المشاكل اللي في اللستة دي وإنت بتدور.. طنشها وكمل تدوير
                // (زي مثلاً إن العنصر لسه مش موجود، متضربش Error، استنى شوية كمان)
                .ignoreAll(getExceptions());
    }


    // 4. دي ميثود مساعدة، وظيفتها ترجع "لستة" فيها أنواع المشاكل (Exceptions) اللي عاوزين نطنشها
    private List<Class<? extends Exception>> getExceptions() {
        // بنعمل لستة فاضية (شنطة) عشان نحط فيها أنواع الايرورز
        List<Class<? extends Exception>> exceptions = new ArrayList<>();
        // ضيفنا أول مشكلة: "العنصر مش موجود أصلاً" (لسه بيحمل)
        exceptions.add(NoSuchElementException.class);
        // ضيفنا تاني مشكلة: "العنصر قديم" (الصفحة عملت ريفريش والعنصر اتغير مكانه في الميموري)
        exceptions.add(StaleElementReferenceException.class);
        // ضيفنا تالت مشكلة: "العنصر موجود بس مش عارف اتفاعل معاه" (ممكن لسه Disabled)
        exceptions.add(ElementNotInteractableException.class);
        // ضيفنا رابع مشكلة: "حاجة تانية مغطية عليه" (زي إعلان أو Loading Spinner)
        exceptions.add(ElementClickInterceptedException.class);
        // بنرجع اللستة مليانة عشان نستخدمها فوق في (ignoreAll)
        return exceptions;
    }
}