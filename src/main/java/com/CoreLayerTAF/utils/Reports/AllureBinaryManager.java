package com.CoreLayerTAF.utils.Reports;

// تأكد من عمل Import للكلاسات دي حسب مسارها في البروجكت بتاعك
import com.CoreLayerTAF.utils.Logs.LogsManager;
import com.CoreLayerTAF.utils.OSUtils;
import com.CoreLayerTAF.utils.TerminalUtils;



import org.jsoup.Jsoup;

import java.io.BufferedInputStream;
import java.io.OutputStream;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

public class AllureBinaryManager {

    // 1. LazyHolder: To fetch the latest version dynamically
    private static class LazyHolder {
        static final String VERSION = resolveVersion();

        private static String resolveVersion() {
            try {
                String url = Jsoup.connect("https://github.com/allure-framework/allure2/releases/latest")
                        .followRedirects(true).execute().url().toString();
                return url.split("/tag/")[1];
            } catch (Exception e) {
                throw new IllegalStateException("Unable to resolve Allure version", e);
            }
        }
    }

    // 2. Main Public Method: Handles the entire process
    public static void downloadAndExtract() {
        try {
            String version = LazyHolder.VERSION;
            Path extractionDir = Paths.get(AllureConstants.EXTRACTION_DIR.toString(), "allure-" + version);

            // Check if already extracted (Saves execution time)
            if (Files.exists(extractionDir)) {
                LogsManager.info("Allure binaries already exist.");
                return;
            }

            // Download and Extract
            Path zipPath = downloadZip(version);
            extractZip(zipPath);
            LogsManager.info("Allure binaries downloaded and extracted.");

            // Give execute permissions to the binary if not on Windows
            if (OSUtils.getCurrentOS() != OSUtils.OS.WINDOWS) {
                TerminalUtils.executeTerminalCommand("chmod", "u+x", getExecutable().toString());
            }

            // Clean up the zip file to save space
            Files.deleteIfExists(zipPath);

        } catch (Exception e) {
            LogsManager.error("Error downloading or extracting binaries: " + e.getMessage());
        }
    }

    // 3. Public Method: Returns the executable path based on OS
    public static Path getExecutable() {
        String version = LazyHolder.VERSION;
        Path binaryPath = Paths.get(AllureConstants.EXTRACTION_DIR.toString(), "allure-" + version, "bin", "allure");

        return OSUtils.getCurrentOS() == OSUtils.OS.WINDOWS
                ? binaryPath.resolveSibling(binaryPath.getFileName() + ".bat")
                : binaryPath;
    }

    // 4. Private Helper: Downloads the ZIP file
    private static Path downloadZip(String version) {
        try {
            String url = "https://repo.maven.apache.org/maven2/io/qameta/allure/allure-commandline/" + version + "/allure-commandline-" + version + ".zip";
            Path zipFile = Paths.get(AllureConstants.EXTRACTION_DIR.toString(), "allure-" + version + ".zip");

            if (!Files.exists(zipFile)) {
                Files.createDirectories(AllureConstants.EXTRACTION_DIR);
                try (BufferedInputStream in = new BufferedInputStream(new URI(url).toURL().openStream());
                     OutputStream out = Files.newOutputStream(zipFile)) {
                    in.transferTo(out);
                }
            }
            return zipFile;
        } catch (Exception e) {
            LogsManager.error("Error downloading Allure zip file: " + e.getMessage());
            return Paths.get("");
        }
    }

    // 5. Private Helper: Extracts the ZIP file
    private static void extractZip(Path zipPath) {
        try (ZipInputStream zipInputStream = new ZipInputStream(Files.newInputStream(zipPath))) {
            ZipEntry entry;
            while ((entry = zipInputStream.getNextEntry()) != null) {
                // Using entry.getName() directly to avoid File.separator issues
                Path filePath = Paths.get(AllureConstants.EXTRACTION_DIR.toString(), entry.getName());

                if (entry.isDirectory()) {
                    Files.createDirectories(filePath);
                } else {
                    Files.createDirectories(filePath.getParent());
                    Files.copy(zipInputStream, filePath);
                }
            }
        } catch (Exception e) {
            LogsManager.error("Error extracting Allure zip file: " + e.getMessage());
        }
    }
}