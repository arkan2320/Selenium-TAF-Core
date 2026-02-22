package com.CoreLayerTAF.drivers; // 1. اتأكد من اسم الباكدج عندك

import com.CoreLayerTAF.Validation.HardAssert;
import com.CoreLayerTAF.Validation.SoftAssert;
import com.CoreLayerTAF.utils.Actions.AlertActions;
import com.CoreLayerTAF.utils.Actions.BrowserActions;
import com.CoreLayerTAF.utils.Actions.ElementActions;
import com.CoreLayerTAF.utils.Actions.FrameActions;
import com.CoreLayerTAF.utils.Logs.LogsManager;
import com.CoreLayerTAF.utils.dataReader.PropertyReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ThreadGuard; // 2. دي مكتبة سيلينيوم للحماية
// اعمل import للـ PropertyReader والـ Browser Enum لو طلبوا

public class GUIDriver {

    // بيقرأ نوع المتصفح من ملف الكونفيج (زي "chrome")
    private final String browser = PropertyReader.getProperty("browserType");

    // الخزنة الخاصة بكل Thread
    private ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();

    // الكونستركتور: بيشتغل أول ما تنادي new GUIDriver()
    public GUIDriver() {

        // 1. حول النص "chrome" لـ Enum (CHROME)
        Browser browserType = Browser.valueOf(browser.toUpperCase());
        // logs
        LogsManager.info("Initializing WebDriver for browser: " + browserType);
        // 2. هات الفاكتوري المناسب من الـ Enum الذكي
        AbstractDriver abstractDriver = browserType.getDriverFactory();
        // 3. اصنع الدرايفر وحطه جوه "حراسة" (ThreadGuard) عشان نضمن الأمان التام
        WebDriver driver = ThreadGuard.protect(abstractDriver.CreateDriver());
        // 4. حطه في الخزنة
        driverThreadLocal.set(driver);
    }

    // عشان التست كلاس ياخد الدرايفر يشتغل بيه
    public WebDriver get() {
        return driverThreadLocal.get();
    }

    // عشان يقفل الدرايفر وينظف الخزنة
    public void quitDriver() {
        if (driverThreadLocal.get() != null) {
            driverThreadLocal.get().quit();
            driverThreadLocal.remove(); // مهم جداً عشان الميموري
        }
    }
    // ==========================================
    // Action Classes Getters (مديرين الأكشنز)
    // ==========================================

    // 1. للتحكم في المتصفح (Refresh, Back, Navigate, etc..)
    public BrowserActions browser() {
        return new BrowserActions(get());
    }

    // 2. للتعامل مع العناصر (Click, Type, GetText, etc..)
    public ElementActions element() {
        return new ElementActions(get());
    }

    // 3. للتعامل مع الرسايل المنبثقة (Accept, Dismiss, GetText)
    public AlertActions alert() {
        return new AlertActions(get());
    }

    // 4. للتعامل مع الـ IFrames (Switch To Frame, Default Content)
    public FrameActions frame() {
        return new FrameActions(get());
    }

    // 5. للتعامل مع الـ Hard Assertions (بيوقف التست فوراً لو النتيجة غلط)
    // بنفترض إن كلاس الـ Hard Assert عندك اسمه Validations أو HardAssert
    public HardAssert hardAssert() {
        return new HardAssert(get());
    }
    // 6. للتعامل مع الـ Soft Assertions (بيسجل الغلط ويكمل التست للآخر)
    // بنفترض إن كلاس الـ Soft Assert عندك اسمه SoftValidations أو SoftAssert
    public SoftAssert softAssert() {
        return new SoftAssert(get());
    }
}