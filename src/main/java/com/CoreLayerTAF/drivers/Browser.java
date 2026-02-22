package com.CoreLayerTAF.drivers;


/**
 * 🛡️ Browser Enum (قائمة المتصفحات الذكية)
 * ==========================================
 * * 1. ليه عملناه؟ (The Menu Concept):
 * - ده عامل زي "قائمة الطعام" في المطعم. بيجبر المبرمج يختار واحد من المتصفحات دي بس (CHROME, EDGE, etc).
 * - بيحمينا من "الغلطات الإملائية" (Typos). مستحيل حد يكتب "chrom" بالغلط والكود يضرب منه.
 * * 2. السحر اللي فيه (No More If/Else):
 * - بدل ما نكتب جمل شرطية كتيرة في كلاس الـ Factory (لو كروم اعمل كذا.. لو إيدج اعمل كذا)..
 * - إحنا دمجنا الكود هنا. كل زرار في القائمة دي "ذكي"، وجواه كود بيعرف ينادي على الفاكتوري بتاعه.
 * * 3. الخلاصة:
 * - ده مش ملف داتا، ده "موجه أوامر" بيخلي كود الـ DriverFactory سطر واحد بس ونضيف.
 */
public enum Browser {
    // دول المتصفحات اللي عندنا
    CHROME {
        @Override
        public AbstractDriver getDriverFactory() {
            return new ChromeFactory(); // ده كلاس الفاكتوري اللي عملناه قبل كده
        }
    },

    EDGE {
        @Override
        public AbstractDriver getDriverFactory() {
            return new EdgeFactory();
        }
    }; // <-- متنساش السيمي كولون دي مهمة جداً في الـ Enum

    // دي الميثود الـ Abstract اللي بتجبرهم يرجعوا درايفر
    public abstract AbstractDriver getDriverFactory();
}

