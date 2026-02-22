package com.CoreLayerTAF.utils.Reports;

import com.CoreLayerTAF.utils.Logs.LogsManager;
import com.google.common.collect.ImmutableMap;

// دول الـ Static Imports اللي بيجيبوا الفنكشنز من غير ما نكتب اسم الكلاس كل شوية
import static com.CoreLayerTAF.utils.dataReader.PropertyReader.getProperty;
import static com.github.automatedowl.tools.AllureEnvironmentWriter.allureEnvironmentWriter;

public class AllureEnvironmentManager {

    public static void setEnvironmentVariables() {

        // الفنكشن دي بتكتب ملف xml جواه كل المتغيرات دي عشان Allure يقرأه
        allureEnvironmentWriter(
                ImmutableMap.<String, String>builder()
                        .put("OS", System.getProperty("os.name")) // عدلت دي عشان تجيب نظام التشغيل من الجافا علطول
                        .put("Java version:", System.getProperty("java.runtime.version")) // ودي كمان من الجافا
                        .put("Browser", getProperty("browserType"))
                        .put("Execution Type", getProperty("executionType"))
                        .put("URL", getProperty("baseUrlWeb"))
                        .build(), String.valueOf(AllureConstants.RESULTS_FOLDER)
        );

        LogsManager.info("Allure environment variables set.");

        // السطر ده بينادي على كلاس تاني واضح إنه لسه هيتعمل أو معمول عندك
        AllureBinaryManager.downloadAndExtract();
    }
}