package Utils.java.Utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitUtil {

    private static final long DEFAULT_TIMEOUT = 20; // seconds

    /**
     * Wait for element based on condition type (PageFactory WebElements)
     *
     * @param driver        WebDriver instance
     * @param element       WebElement from PageFactory
     * @param conditionType "visible", "clickable", "invisible", "selected", "enabled", "text"
     * @param value         Optional value (used for "text" check). Pass null for others.
     * @return WebElement (if applicable), or null for conditions like "invisible"
     */
    public static WebElement waitForCondition(WebDriver driver, WebElement element, String conditionType, String value) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT));

        switch (conditionType.toLowerCase()) {
            case "visible":
                return wait.until(ExpectedConditions.visibilityOf(element));

            case "clickable":
                return wait.until(ExpectedConditions.elementToBeClickable(element));

            case "invisible":
                wait.until(ExpectedConditions.invisibilityOf(element));
                return null;

            case "selected":
                wait.until(ExpectedConditions.elementToBeSelected(element));
                return element;

            case "enabled":
                wait.until(driver1 -> element.isEnabled());
                return element;

            case "text":
                if (value == null) {
                    throw new IllegalArgumentException("Text value must be provided for 'text' condition");
                }
                wait.until(ExpectedConditions.textToBePresentInElement(element, value));
                return element;

            default:
                throw new IllegalArgumentException("Unsupported condition type: " + conditionType);
        }
    }
}
