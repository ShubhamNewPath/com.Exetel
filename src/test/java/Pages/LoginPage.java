package Pages;

import Utils.WaitUtil;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

    private AppiumDriver driver;

    // Android locator
    @FindBy(id = "com.android.permissioncontroller:id/permission_allow_button") private WebElement notificationAllowBtn;
    @FindBy(id = "com.android.permissioncontroller:id/permission_deny_button") private WebElement notificationNotAllowBtn;
    @FindBy(xpath="//android.widget.TextView[@text='WELCOME TO EXETEL']")private WebElement exetelMsgLbl;
    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup[2]/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[2]/android.widget.FrameLayout/android.view.ViewGroup" +
            "/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[2]") private WebElement getStartedBtn;
    @FindBy(xpath="//android.widget.EditText[@resource-id='text-input-flat']")private  WebElement emailInputTxt;
    @FindBy(className = "android.view.ViewGroup") private WebElement nextBtn;
    @FindBy(className = "android.widget.EditText") private WebElement postCodeTxt;
    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup[2]/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[2]/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup" +
            "/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[2]/android.view.ViewGroup/android.view.ViewGroup") private WebElement loginBtn;
    @FindBy(xpath = "//android.view.ViewGroup[@resource-id='modal-surface']/android.view.ViewGroup[3]")private WebElement tryAgianBtn;
    @FindBy(xpath="//android.view.ViewGroup[@resource-id='modal-surface']/android.view.ViewGroup[4]") private WebElement signInWithCustIdBtn;
    @FindBy(xpath="//android.widget.EditText[contains(text(),'Enter your Customer ID')]")private WebElement custIdTxt;
    @FindBy(xpath="//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup[2]" +
            "/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[2]/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup" +
            "/android.view.ViewGroup/android.view.ViewGroup" +
            "/android.view.ViewGroup/android.view.ViewGroup[2]/android.view.ViewGroup/android.view.ViewGroup") private WebElement loginBtnCustIdScn;

    // Constructor
    public LoginPage(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }


    public void clickOnNotificationAllowBtn() {
        notificationAllowBtn.click();
    }

    public void clickOnNotificationNotAllowBtn() {
        notificationNotAllowBtn.click();
    }

    public String getTxtExetel()
    {
        WebElement text=WaitUtil.waitForCondition(driver,exetelMsgLbl,"visible",null);
        assert text != null;
        return text.getText();
    }
    public void ClickGetStartedBtn()
    {
        getStartedBtn.click();
    }
    public void EnterEmail(String email)
    {
        emailInputTxt.clear();
        emailInputTxt.sendKeys(email);
    }
    public void ClickNextBtn()
    {
        nextBtn.click();
    }
    public void EnterPostcode(String Postcode)
    {
        postCodeTxt.clear();
        postCodeTxt.sendKeys(Postcode);
    }
    public void ClickLoginBtn()
    {
        loginBtn.click();
    }
    public void ClickTryAgain()
    {
        tryAgianBtn.click();
    }
    public void ClickSignInWithCustId()
    {
        signInWithCustIdBtn.click();
    }


    public void ClickOnGetStartedBtn() {
        getStartedBtn.click();
    }
    public void EnterCustId(String custId)
    {
        custIdTxt.clear();;
        custIdTxt.sendKeys(custId);
    }
    public void ClickloginBtnCustIdScn()
    {
        loginBtnCustIdScn.click();
    }
}
