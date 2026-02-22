package com.CoreLayerTAF.utils;


public class OSUtils {

    // 1. بنعرف قائمة الأنظمة المتاحة عندنا
    public enum OS {
        WINDOWS, MAC, LINUX, OTHER
    }

    // 2. الفنكشن اللي بتكشف على الجهاز
    public static OS getCurrentOS() {
        // بنجيب اسم النظام من الجافا وبنخليه حروف صغيرة عشان المقارنة
        String os = System.getProperty("os.name").toLowerCase();

        if (os.contains("win")) {
            return OS.WINDOWS;
        }
        if (os.contains("mac")) {
            return OS.MAC;
        }
        if (os.contains("nix") || os.contains("nux")) {
            return OS.LINUX;
        }

        return OS.OTHER;
    }
}
