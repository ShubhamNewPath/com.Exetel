package Utils.java.Utils;

import Utils.TimeStampUtil;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.WebDriver;

import java.net.URL;
import java.util.HashMap;

public class DriverFactory {

    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static void setDriver(String username, String accessKey, String appUrl,
                                 String deviceName, String platformVersion) throws Exception {

        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setDeviceName(deviceName);
        options.setPlatformVersion(platformVersion);
        options.setApp(appUrl);
        options.setAutoGrantPermissions(true);

        // ✅ All BrowserStack-specific options go under bstack:options
        HashMap<String, Object> bstackOptions = new HashMap<>();
        bstackOptions.put("projectName", "Exetel App");
        bstackOptions.put("buildName", "Exetel_" + TimeStampUtil.getDateTimeStamp());
        bstackOptions.put("sessionName", "Test on " + deviceName);

        // ✅ Logs & debugging
        bstackOptions.put("deviceLogs", true);   // Enable ADB logs
        bstackOptions.put("networkLogs", true);  // Enable network logs
        bstackOptions.put("debug", true);        // Enable visual logs/screenshots
        bstackOptions.put("video", true);        // Video recording

        // Attach bstack:options
        options.setCapability("bstack:options", bstackOptions);

        WebDriver androidDriver = new AndroidDriver(
                new URL("https://" + username + ":" + accessKey + "@hub.browserstack.com/wd/hub"),
                options
        );
        driver.set(androidDriver);
    }

    public static WebDriver getDriver() {
        return driver.get();
    }

    public static void quitDriver() {
        driver.get().quit();
        driver.remove();
    }
}
