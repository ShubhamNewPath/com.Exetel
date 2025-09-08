package Utils;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.WebDriver;

import java.net.URL;
import java.util.HashMap;

public class DriverFactory {

    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static void setDriver(String username, String accessKey, String appUrl,
                                 String deviceName, String platformVersion,
                                 String executionEnv) throws Exception {

        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setDeviceName(deviceName);
        options.setPlatformVersion(platformVersion);
        options.setApp(appUrl);
        options.setAutoGrantPermissions(true);

        WebDriver androidDriver;

        if ("local".equalsIgnoreCase(executionEnv)) {
            // ✅ Local execution (Appium server running on your machine)
            androidDriver = new AndroidDriver(
                    new URL("http://127.0.0.1:4723"), options
            );

        } else {
            // ✅ BrowserStack execution
            HashMap<String, Object> bstackOptions = new HashMap<>();
            bstackOptions.put("projectName", "Exetel App");
            bstackOptions.put("buildName", "Exetel_" + TimeStampUtil.getDateTimeStamp());
            bstackOptions.put("sessionName", "Test on " + deviceName);
            bstackOptions.put("deviceLogs", true);
            bstackOptions.put("networkLogs", true);
            bstackOptions.put("debug", true);
            bstackOptions.put("video", true);

            options.setCapability("bstack:options", bstackOptions);

            androidDriver = new AndroidDriver(
                    new URL("https://" + username + ":" + accessKey + "@hub.browserstack.com/wd/hub"),
                    options
            );
        }

        driver.set(androidDriver);
    }

    public static WebDriver getDriver() {
        return driver.get();
    }

    public static void quitDriver() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
}
