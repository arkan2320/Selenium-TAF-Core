package com.CoreLayerTAF.utils.Reports; // اتأكد إن دي نفس الباكدج عندك

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;

public class AllureConstants {

    // Paths > final - static

    // بنجيب مسار المشروع الأساسي ومسار اليوزر في نظام التشغيل
    public static final Path USER_DIR = Paths.get(System.getProperty("user.dir"), File.separator);
    public static final Path USER_HOME = Paths.get(System.getProperty("user.home"), File.separator);

    // مسارات الفولدرات اللي Allure هيطلع فيها النتائج والتقارير
    public static final Path RESULTS_FOLDER = Paths.get(String.valueOf(USER_DIR), "test-output", "allure-results", File.separator);
    public static final Path REPORT_PATH = Paths.get(String.valueOf(USER_DIR), "test-output", "reports", File.separator); //single report .html
    public static final Path FULL_REPORT_PATH = Paths.get(String.valueOf(USER_DIR), "test-output", "full-report", File.separator);

    // مسارات الهيستوري (عشان التقرير يقارن النتيجة الحالية باللي قبلها)
    public static final Path HISTORY_FOLDER = Paths.get(FULL_REPORT_PATH.toString(), "history", File.separator); //after allure generate
    public static final Path RESULTS_HISTORY_FOLDER = Paths.get(RESULTS_FOLDER.toString(), "history", File.separator); // copy generated history

    // ثوابت لأسماء الملفات والامتدادات
    public static final String INDEX_HTML = "index.html";
    public static final String REPORT_PREFIX = "AllureReport_"; //timestamp
    public static final String REPORT_EXTENSION = ".html";

    // رابط تحميل ملفات Allure (لو هتنزلها أوتوماتيك من الكود)
    public static final String ALLURE_ZIP_BASE_URL = "https://repo.maven.apache.org/maven2/io/qameta/allure/allure-commandline/";

    // مسار فك الضغط جوه فولدر .m2 بتاع مافن
    public static final Path EXTRACTION_DIR = Paths.get(String.valueOf(USER_HOME), ".m2/repository/allure", File.separator);

}