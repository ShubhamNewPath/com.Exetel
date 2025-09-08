package base;

import Utils.BrowserStackLogDownloader;
import Utils.BrowserStackUtils;
import Utils.TimeStampUtil;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import Utils.DriverFactory;
import org.yaml.snakeyaml.Yaml;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

public class BaseTest {

    protected String USERNAME = "nsinnott_TLtHR8";
    protected String ACCESS_KEY = "ysAxCsqjuqnv93opgVrm";
    protected String APK_PATH = "C:\\Build\\Exetel\\Exetel-dev-0409.apk";
    protected String appUrl;

    // 👇 default to browserstack, can override via -DexecutionEnv=local
    protected String executionEnv = System.getProperty("executionEnv", "browserstack");

    @BeforeMethod(alwaysRun = true)
    public void setUp(Object[] params) throws Exception {

        Map<String, String> platform = (Map<String, String>) params[0];
        String deviceName = platform.get("deviceName");
        String osVersion = platform.get("osVersion");

        if ("browserstack".equalsIgnoreCase(executionEnv)) {
            if (appUrl == null) {
                appUrl = BrowserStackUtils.uploadApp(USERNAME, ACCESS_KEY, APK_PATH);
            }
            DriverFactory.setDriver(USERNAME, ACCESS_KEY, appUrl, deviceName, osVersion, "browserstack");

        } else {
            // local execution → use local APK
            DriverFactory.setDriver("", "", APK_PATH, deviceName, osVersion, "local");

        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        try {
            if ("browserstack".equalsIgnoreCase(executionEnv) && DriverFactory.getDriver() != null) {
                String sessionId = ((RemoteWebDriver) DriverFactory.getDriver())
                        .getSessionId().toString();

                new File("logs").mkdirs();

                BrowserStackLogDownloader.downloadLogs(
                        USERNAME, ACCESS_KEY, sessionId,
                        "appium", "logs/appium_" + TimeStampUtil.getDateTimeStamp() + "_" + sessionId + ".log"
                );
                BrowserStackLogDownloader.downloadLogs(
                        USERNAME, ACCESS_KEY, sessionId,
                        "device", "logs/device_" + TimeStampUtil.getDateTimeStamp() + "_" + sessionId + ".log"
                );
                BrowserStackLogDownloader.downloadLogs(
                        USERNAME, ACCESS_KEY, sessionId,
                        "network", "logs/network_" + TimeStampUtil.getDateTimeStamp() + "_" + sessionId + ".json"
                );

                System.out.println("✅ Logs saved for session: " + sessionId);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DriverFactory.quitDriver();
        }
    }

    // ✅ Load correct devices list depending on executionEnv
    protected List<Map<String, String>> getPlatforms() throws Exception {
        Yaml yaml = new Yaml();
        try (InputStream inputStream = new FileInputStream("src/main/resources/config.yml")) {
            Map<String, Object> config = yaml.load(inputStream);

            // choose block based on executionEnv
            return (List<Map<String, String>>) config.get(executionEnv);
        }
    }
}
