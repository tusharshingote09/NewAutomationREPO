package utilities;

import java.io.FileInputStream;
import java.util.Properties;

public class PropertyUtils {

    static Properties properties;

    static {

        try {

            FileInputStream file =
                    new FileInputStream(
                            System.getProperty("user.dir")
                            + "/src/main/resources/config.properties");

            properties = new Properties();

            properties.load(file);

        }

        catch (Exception e) {

            System.out.println("Property File Not Found");

            e.printStackTrace();
        }
    }

    public static String getProperty(String key) {

        return properties.getProperty(key);
    }
}