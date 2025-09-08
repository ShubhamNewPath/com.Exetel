package tests;
import base.BaseTest;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import Pages.LoginPage;
import Utils.DriverFactory;

import java.time.Duration;
import java.util.List;
import java.util.Map;

public class LoginTest extends BaseTest {

    @DataProvider(name = "devices")
    public Object[] getDevices() throws Exception {
        List<Map<String, String>> platforms = getPlatforms();
        return platforms.toArray();
    }

    @Test(dataProvider = "devices")
    public void testLogin(Map<String, String> platform) throws InterruptedException {
        AppiumDriver driver = (AppiumDriver) DriverFactory.getDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        // Add assertions here
        System.out.println("✅ Login test executed on " + platform.get("deviceName"));
        Thread.sleep(10000);
        LoginPage log = new LoginPage(driver);
       // log.clickOnNotificationAllowBtn();
       // Assert.assertEquals(log.getTextOfExetel(),"WELCOME TO EXETEL");
        log.ClickOnGetStartedBtn();
        log.EnterEmail("deepak@newpath.com.au");
        log.ClickNextBtn();
        log.EnterPostcode("4444");
        log.ClickLoginBtn();
        log.ClickSignInWithCustId();
        log.EnterCustId("999812655");
        log.ClickloginBtnCustIdScn();
        System.out.println("button app opend");
    }
}
