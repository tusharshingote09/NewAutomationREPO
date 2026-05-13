package variables;

import utilities.PropertyUtils;

public class TestData {

    public static String url =
            PropertyUtils.getProperty("url");

    public static String username =
            PropertyUtils.getProperty("username");

    public static String password =
            PropertyUtils.getProperty("password");
}