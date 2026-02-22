package com.CoreLayerTAF.utils.dataReader;

import com.jayway.jsonpath.JsonPath;
import com.CoreLayerTAF.utils.Logs.LogsManager;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import java.io.FileReader;

public class JsonReader {

    /**
     * 📂 JsonReader Utility Class
     * -----------------------------------------------------------------------------------------
     * 🎯 وظيفته (The Goal):
     * الكلاس ده عامل زي "أمين المخزن" الشاطر. بتدي له مفتاح المخزن (اسم ملف الـ JSON)،
     * وهو بيدخل يلم كل البضاعة (الداتا) اللي جوه ويرتبها عنده، عشان لما تطلب منه أي حاجة
     * (زي username أو password) يطلعها لك في ثانية من غير ما يروح يفتح الملف تاني.
     *
     * ⚙️ طريقة الشغل (How it Works):
     * 1️⃣ خطوة التحضير (Constructor):
     * - أول ما بتعمل (new JsonReader("LoginData"))، هو بيجري يفتح ملف "LoginData.json".
     * - بيستخدم (JSONParser) عشان يفهم الكلام اللي جوه الملف ويحوله لـ Object.
     * - بيحول الـ Object ده لـ نص كبير (String) ويخزنه في متغير اسمه (jsonContent)
     * عشان يفضل معاه طول ما التيست شغال.
     *
     * 2️⃣ خطوة التوزيع (getJsonData):
     * - لما بتقوله هاتلي (valid.username)، هو بيستخدم مكتبة ذكية اسمها (JsonPath).
     * - الـ JsonPath دي عاملة زي الـ GPS، بتدخل جوه النص الكبير اللي خزنناه،
     * وتدور على العنوان اللي أنت بعته، وترجعلك القيمة اللي جواه بالظبط.
     *
     * 💡 الخلاصة:
     * بنقرأ الملف مرة واحدة بس في الأول (Performance 🚀)، وبعد كده بنسحب منه براحتنا.
     * -----------------------------------------------------------------------------------------
     */

    String TestDataPath = "src/test/resources/test-data";
    String jsonContent;
    String JsonFileName;


    public JsonReader(String JsonFileName) {
        this.JsonFileName = JsonFileName;
        try {
            JSONObject data = (JSONObject) new JSONParser().parse(new FileReader(TestDataPath + "\\" + JsonFileName+".json"));
            this.jsonContent = data.toJSONString();
        } catch (Exception e) {
            LogsManager.error("Error while reading JSON file: " + e.getMessage());
        }
    }

    //vailid.username -> fieldPath
    public String getJsonData(String fieldPath){
        try{
            return JsonPath.read(jsonContent, fieldPath).toString();
        }
        catch (Exception e){
            System.out.println("Error while parsing JSON data: " + e.getMessage());
            return "";
        }

    }
}
