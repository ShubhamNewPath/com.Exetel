package Utils.java.Utils;



import java.text.SimpleDateFormat;
import java.util.Date;

public class TimeStampUtil {

    // Example: 2025-09-06_10-32-45
    public static String getDateTimeStamp() {
        return new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
    }

    // Example: 2025-09-06
    public static String getDateStamp() {
        return new SimpleDateFormat("yyyy-MM-dd").format(new Date());
    }

    // Example: 10-32-45
    public static String getTimeStamp() {
        return new SimpleDateFormat("HH-mm-ss").format(new Date());
    }
}
