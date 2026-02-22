package com.CoreLayerTAF.utils;
import com.CoreLayerTAF.utils.Logs.LogsManager;
import com.CoreLayerTAF.utils.dataReader.PropertyReader;

import java.io.File;
import java.nio.file.*;

public class FileUtils {

    private static final String  USER_DIR = PropertyReader.getProperty("user.dir")+File.separator;

    private FileUtils() {
        // Prevent instantiation
    }

    // الطريقة الجديدة الـ Robust
    public static void renameFile(String oldName, String newName) {
        try {
            // 1. بنحدد المسار باستخدام كلاس Paths الحديث
            Path source = Paths.get(USER_DIR + oldName);
            Path target = Paths.get(USER_DIR + newName);

            // 2. بنستخدم Files.move وبنقوله لو لقيت ملف بنفس الاسم مكانه، اعمله Replace
            Files.move(source, target, StandardCopyOption.REPLACE_EXISTING);

            LogsManager.info("File renamed successfully from " + oldName + " to " + newName);

        } catch (NoSuchFileException e) {
            // لو الملف القديم مش موجود أصلاً
            LogsManager.error("Failed to rename: The file '" + oldName + "' does not exist.");

        } catch (FileSystemException e) {
            // 🎯 دي بقى الصياعة: لو الملف قيد الاستخدام أو مفتوح في برنامج تاني هيمسكها هنا
            LogsManager.error("Failed to rename: The file is currently IN USE or locked by another process. " + e.getMessage());

        } catch (Exception e) {
            // أي مشكلة تانية غير متوقعة
            LogsManager.error("Unexpected error while renaming file: " + e.getMessage());
        }
    }

    // 2. creating Directory (إنشاء فولدر جديد)
    public static void createDirectory(String directoryPath) {
        File directory = new File(USER_DIR +directoryPath);

        // لو الفولدر مش موجود، اعمله
        if (!directory.exists()) {
             directory.mkdirs(); // بنستخدم mkdirs عشان لو المسار فيه كذا فولدر جوه بعض يعملهم كلهم
            LogsManager.info("The file is created"+ directoryPath);
        }

    }

    // cleaning Directory
    public static void cleanDirectory(String directoryPath) {
        try {
            File directory = new File(USER_DIR +directoryPath);
            org.apache.commons.io.FileUtils.deleteQuietly(directory);
        } catch (Exception e) {
            LogsManager.error("Failed to clean directory: " +  e.getMessage());
        }
    }
}
