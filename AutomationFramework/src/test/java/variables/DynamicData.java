package variables;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DynamicData {

    public static String getUniqueData(
            String text) {

        DateTimeFormatter formatter =
                DateTimeFormatter
                        .ofPattern("yyyyMMddHHmmss");

        return text + "_"
                + LocalDateTime.now()
                .format(formatter);
    }
}