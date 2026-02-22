package com.CoreLayerTAF.utils;
 // اتأكد إن الباكدج عندك صح

public class TimeManager {

    // 1. دي بتجيب التاريخ والوقت بشكل مقروء (عشان نسمي بيه السكرين شوت والتقارير)
    // النتيجة هتكون زي: 2023-10-05_03-30-15
    //screenshots - logs - reports
    public static String getTimestamp() {
        return new java.text.SimpleDateFormat("yyyy-MM-dd_hh-mm-ss").format(new java.util.Date());
    }

    // 2. دي بتجيب وقت "رقمي" بس (عدد الثواني من سنة 1970)
    // بنستخدمها عشان نعمل داتا مابتتكررش (Unique Data) زي إيميلات
    // unique timestamp for each data
    public static String getSimpleTimestamp() {
        //return a timestamp in numbers only
        return Long.toString(System.currentTimeMillis());
    }
}