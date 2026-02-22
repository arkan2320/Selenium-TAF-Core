package com.CoreLayerTAF.Media;

import com.CoreLayerTAF.utils.FileUtils;
import com.CoreLayerTAF.utils.Logs.LogsManager;
import org.monte.media.Format;
import org.monte.media.Registry;
import org.monte.media.math.Rational;
import org.monte.screenrecorder.ScreenRecorder;

import java.awt.*;
import java.io.File;
import java.io.IOException;

import static org.monte.media.FormatKeys.*;
import static org.monte.media.VideoFormatKeys.*;

public class RecordManager extends ScreenRecorder {

    private static ScreenRecorder screenRecorder;
    private String name;
    // مسار حفظ الفيديوهات (ممكن تقرأه من الـ properties لو حابب)
    public static final String RECORDINGS_PATH = "test-output/recordings/";

    // 1. الكونستراكتور بتاعنا عشان نمرر فيه اسم التست
    public RecordManager(GraphicsConfiguration cfg, Rectangle captureArea, Format fileFormat,
                         Format screenFormat, Format mouseFormat, Format audioFormat, File movieFolder, String name)
            throws IOException, AWTException {
        super(cfg, captureArea, fileFormat, screenFormat, mouseFormat, audioFormat, movieFolder);
        this.name = name;
    }

    // 2. بنعمل Override للميثود دي عشان نسمي الفيديو باسم التست + الوقت (عشان مفيش حاجة تتمسح)
    @Override
    protected File createMovieFile(Format fileFormat) throws IOException {
        if (!movieFolder.exists()) {
            movieFolder.mkdirs();
        }
        return new File(movieFolder, name + "." + Registry.getInstance().getExtension(fileFormat));
    }

    // 3. زرار الـ Start
    public static void startRecording(String testName) {
        try {
            // بنستخدم كلاس FileUtils بتاعك عشان نكريت الفولدر لو مش موجود
            FileUtils.createDirectory(RECORDINGS_PATH);
            File file = new File(RECORDINGS_PATH);

            // بنحدد مقاس الشاشة (عشان يصور الشاشة كلها)
            Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
            Rectangle captureSize = new Rectangle(0, 0, screenSize.width, screenSize.height);

            GraphicsConfiguration gc = GraphicsEnvironment
                    .getLocalGraphicsEnvironment()
                    .getDefaultScreenDevice()
                    .getDefaultConfiguration();

            // بنظبط إعدادات جودة الفيديو والصيغة (AVI)
            screenRecorder = new RecordManager(gc, captureSize,
                    new Format(MediaTypeKey, MediaType.FILE, MimeTypeKey, MIME_AVI),
                    new Format(MediaTypeKey, MediaType.VIDEO, EncodingKey, ENCODING_AVI_TECHSMITH_SCREEN_CAPTURE,
                            CompressorNameKey, ENCODING_AVI_TECHSMITH_SCREEN_CAPTURE,
                            DepthKey, 24, FrameRateKey, Rational.valueOf(15),
                            QualityKey, 1.0f, KeyFrameIntervalKey, 15 * 60),
                    new Format(MediaTypeKey, MediaType.VIDEO, EncodingKey, "black", FrameRateKey, Rational.valueOf(30)),
                    null, file, testName);

            screenRecorder.start();
            LogsManager.info("Started recording video for test: " + testName);

        } catch (Exception e) {
            LogsManager.error("Error starting video recording: " + e.getMessage());
        }
    }

    // 4. زرار الـ Stop
    public static void stopRecording() {
        try {
            if (screenRecorder != null) {
                screenRecorder.stop();
                LogsManager.info("Stopped video recording.");
            }
        } catch (Exception e) {
            LogsManager.error("Error stopping video recording: " + e.getMessage());
        }
    }
}