package com.CoreLayerTAF.drivers;

import org.openqa.selenium.WebDriver;

/**
 * 🏗️ AbstractDrivers Class (The Blueprint / العقد)
 * =================================================
 * * ده الكلاس "الأب" لكل مصانع المتصفحات (Browser Factories).
 * وظيفته الأساسية إنه يطبق الـ Factory Design Pattern، وهو عبارة عن "عقد" بيلزم أي كلاس يورث منه
 * (زي ChromeFactory أو EdgeFactory) إنه ينفذ الميثود اللي اسمها CreateDriver().
 * * 💡 ليه عملنا كده؟
 * 1. Abstraction (تجريد): عشان نخفي تفاصيل الـ Options والـ Capabilities جوه كل Factory لوحده.
 * 2. Flexibility (مرونة): لو حبينا نزود Firefox بكرة، هنعمل Factory جديد يورث من هنا من غير ما نكسر كود التست.
 * 3. Standardization (توحيد): بنضمن إن كل المتصفحات بتخرج من "نفس الباب" وبنفس الهيكلة.
 * * @author Arkan Essam
 */

public abstract class AbstractDriver {

    public abstract WebDriver CreateDriver();
}
