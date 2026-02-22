package com.CoreLayerTAF.utils.Reports;

import com.CoreLayerTAF.utils.Logs.LogsManager;
import io.qameta.allure.Allure;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.core.LoggerContext;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;

public class AllureAttachmentManager {

    //attachScreenShot
    public static void attachScreenshot(String name, String path) {
        try {
            Path screenshot = Path.of(path);
            if (Files.exists(screenshot)) {
                Allure.addAttachment(name, Files.newInputStream(screenshot));
            } else {
                LogsManager.error("Screenshot not found: " + path);
            }
        } catch (Exception e) {
            LogsManager.error("Error attaching screenshot"+ e.getMessage());
        }
    }

    //attach Logs
    public static void attachLogs() {
        try {
            // 1. بنقفل الـ LogManager مؤقتاً عشان نتأكد إن كل الكلام اتكتب في الملف واتحفظ
            LogManager.shutdown();

            // 2. بنحدد مسار ملف اللوج بتاعنا
            File logFile = new File(LogsManager.LOGS_PATH + "logs.log");

            // 3. بنعمل إعادة تشغيل للـ LogManager عشان يكمل شغل مع التستات اللي جاية
            ((LoggerContext) LogManager.getContext(false)).reconfigure();

            // 4. لو الملف موجود، بنقرأ كل الكلام اللي جواه ونرفعه كـ Attachment في Allure
            if (logFile.exists()) {
                Allure.attachment("logs.log", Files.readString(logFile.toPath()));
            }
        } catch (Exception e) {
            LogsManager.error("Error attaching logs" +e.getMessage());
        }
    }

    //attachVideo
    // بنستقبل اسم التست بس
    public static void attachRecords(String testName) {
        try {
            // بنبني المسار أوتوماتيك جوه الفنكشن (بافتراض إن الفيديو بيتحفظ بصيغة avi)
            // لو إنت عامل متغير RECORDINGS_PATH في RecordManager استخدمه هنا
            String videoPath = "test-output/recordings/" + testName + ".avi";
            Path videoFile = Path.of(videoPath);

            if (Files.exists(videoFile)) {
                // بنرفع الفيديو لـ Allure وبندي للمرفق اسم شيك
                Allure.addAttachment(testName + " Video Record", "video/avi", Files.newInputStream(videoFile), "avi");
            } else {
                LogsManager.error("Video record not found to attach for test: " + testName);
            }
        } catch (Exception e) {
            LogsManager.error("Error attaching video record: " + e.getMessage());
        }
    }

}
