package com.CoreLayerTAF.utils.Logs; // اتأكد من الباكدج

import com.CoreLayerTAF.utils.Reports.AllureConstants;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LogsManager {

    public static final String LOGS_PATH = AllureConstants.USER_DIR+"src/test/resources/test-data/";

    // 1. دي الميثود السحرية اللي بتعرف "مين اللي بينده عليا"
    private static Logger logger() {
        // السطر ده هو "الزتونة" وهشرحهولك تحت
        return LogManager.getLogger(Thread.currentThread().getStackTrace()[3].getClassName());
    }

    // 2. دوال الكتابة (عشان نسهل الاستخدام في باقي المشروع)

    public static void info(String message) {
        logger().info(message);
    }

    public static void error(String message) {
        logger().error(message);
    }

    public static void warn(String message) {
        logger().warn(message);
    }

    public static void fatal(String message) {
        logger().fatal(message);
    }

    public static void debug(String message) {
        logger().debug(message);
    }
}