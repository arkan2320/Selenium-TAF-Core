package com.CoreLayerTAF.Listeners;

import com.CoreLayerTAF.Media.RecordManager;
import com.CoreLayerTAF.Media.ScreenshotsManager;
import com.CoreLayerTAF.Validation.SoftAssert;
import com.CoreLayerTAF.drivers.WebDriverProvider;
import com.CoreLayerTAF.utils.FileUtils;
import com.CoreLayerTAF.utils.Logs.LogsManager;
import com.CoreLayerTAF.utils.Reports.AllureAttachmentManager;
import com.CoreLayerTAF.utils.Reports.AllureConstants;
import com.CoreLayerTAF.utils.Reports.AllureEnvironmentManager;
import com.CoreLayerTAF.utils.Reports.AllureReportGenerator;
import com.CoreLayerTAF.utils.dataReader.PropertyReader;
import org.openqa.selenium.WebDriver;
import org.testng.*;

public class TestNGListeners implements IExecutionListener, IInvokedMethodListener, ITestListener {

    // ==========================================
    // 1. IExecutionListener Methods
    // ==========================================

    @Override
    public void onExecutionStart() {
        LogsManager.info("Test Execution started");

        cleanTestOutputDirectories();
        LogsManager.info("Directories cleaned");

        createTestOutputDirectories();
        LogsManager.info("Directories created");

        PropertyReader.loadProperties();
        LogsManager.info("Properties loaded");

        AllureEnvironmentManager.setEnvironmentVariables();
        LogsManager.info("Allure environment set");
    }

    @Override
    public void onExecutionFinish() {
        AllureReportGenerator.generateReports(false);
        AllureReportGenerator.copyHistory();
        AllureReportGenerator.generateReports(true);
        AllureReportGenerator.openReport(AllureReportGenerator.renameReport());
        LogsManager.info("Test Execution Finished");
    }

    // ==========================================
    // 2. IInvokedMethodListener Methods
    // ==========================================

    @Override
    public void beforeInvocation(IInvokedMethod method, ITestResult testResult) {
        LogsManager.info("Starting method: " + method.getTestMethod().getMethodName());
    }

    @Override
    public void afterInvocation(IInvokedMethod method, ITestResult testResult) {
        WebDriver driver = null;

        if (method.isTestMethod()) {
            // 1. نوقف تسجيل الفيديو
            RecordManager.stopRecording();

            // 2. نقفل الـ Soft Assertions كلها
            SoftAssert.assertAll();

            // 3. الكوبري 🌉: بنسحب المتصفح من التست كلاس
            if (testResult.getInstance() instanceof WebDriverProvider provider) {
                driver = provider.getWebDriver();
            }

            // 4. ناخد سكرين شوت حسب نتيجة التست
            switch (testResult.getStatus()) {
                case ITestResult.SUCCESS -> ScreenshotsManager.takeFullPageScreenshot(driver, "passed-" + testResult.getName());
                case ITestResult.FAILURE -> ScreenshotsManager.takeFullPageScreenshot(driver, "failed-" + testResult.getName());
                case ITestResult.SKIP -> ScreenshotsManager.takeFullPageScreenshot(driver, "skipped-" + testResult.getName());
            }

            // 5. نرفع اللوجز والفيديوهات لتقرير Allure
            AllureAttachmentManager.attachLogs();
            AllureAttachmentManager.attachRecords(testResult.getName());
        }
    }

    // ==========================================
    // 3. ITestListener Methods
    // ==========================================

    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        LogsManager.info("Test Case Started: " + testName);

        // بنبدأ نسجل الفيديو باسم التست
        RecordManager.startRecording(testName);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        // اكتفينا باللوجز هنا لأن afterInvocation هتقوم بالباقي
        LogsManager.info("Test Case Passed: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        // اكتفينا باللوجز هنا لأن afterInvocation هتقوم بالباقي
        LogsManager.error("Test Case Failed: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        LogsManager.info("Test Case Skipped: " + result.getMethod().getMethodName());
    }

    // ==========================================
    // Private Helper Methods (الدوال المساعدة)
    // ==========================================

    private void cleanTestOutputDirectories() {
        // تبسيط الكود: بنباصي الـ String بتاع المسار مباشرة
        FileUtils.cleanDirectory(AllureConstants.RESULTS_FOLDER.toString());
        FileUtils.cleanDirectory(ScreenshotsManager.SCREENSHOTS_PATH);
        FileUtils.cleanDirectory(RecordManager.RECORDINGS_PATH);
        FileUtils.cleanDirectory(LogsManager.LOGS_PATH);
    }

    private void createTestOutputDirectories() {
        FileUtils.createDirectory(ScreenshotsManager.SCREENSHOTS_PATH);
        FileUtils.createDirectory(RecordManager.RECORDINGS_PATH);
    }
}