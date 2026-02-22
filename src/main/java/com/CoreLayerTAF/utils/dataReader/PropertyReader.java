package com.CoreLayerTAF.utils.dataReader;

import com.CoreLayerTAF.utils.Logs.LogsManager;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.nio.file.Files;
import java.util.Collection;
import java.util.Properties;

public class PropertyReader {

    public static Properties loadProperties(){

        try {
            Properties prop = new Properties();
            Collection<File> PropertiesFiles ;
            PropertiesFiles = FileUtils.listFiles(new File("src/main/resources"), new String[]{"properties"}, true);
            PropertiesFiles.forEach(file -> {
                try {
                    prop.load(Files.newInputStream(file.toPath()));
                } catch (Exception e) {
                    LogsManager.error("Error while loading properties file: " + file.getName() + " - " + e.getMessage());
                }
                prop.putAll(System.getProperties());
                System.getProperties().putAll(prop);
            });
            return prop;
        }
        catch (Exception e){
            LogsManager.error("Error while loading properties files: " + e.getMessage());
            return null;
        }

    }



    public static String getProperty(String key){

        try {
            return System.getProperty(key);
        }
        catch (Exception e)
        {
           LogsManager.error("Properties could not be loaded: " + e.getMessage());
            return null;
        }
    }
}
