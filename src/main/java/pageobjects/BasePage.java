package pageobjects;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ConfigReader;
import utils.DriverManager;

import java.text.*;
import java.time.Duration;
import java.util.*;

public class BasePage extends DriverManager {

    private static final Logger logger = LogManager.getLogger(BasePage.class);

    protected WebDriverWait wait;

    public BasePage() {
        PageFactory.initElements(
                new AppiumFieldDecorator(
                        DriverManager.getDriver(),
                        Duration.ofSeconds(10)
                ),
                this
        );
        this.wait = new WebDriverWait(driver.get(), Duration.ofSeconds(30));
    }

    private DateFormat dateFormat =
            new SimpleDateFormat("MMMM d, yyyy", Locale.ENGLISH);

    public void waitUntilElementIsVisible(WebElement element) {
        try {
            wait.until(ExpectedConditions.visibilityOf(element));
            logger.info("Element is visible using locator: <{}>", element);
        } catch (NoSuchElementException | TimeoutException e) {
            logger.error("Element is not visible using locator: <{}>", element);
        }
    }

    public void waitUntilElementIsClickable(WebElement element) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(element));
            logger.info("Element is clickable using locator: <{}>", element);
        } catch (NoSuchElementException | ElementClickInterceptedException | TimeoutException e) {
            logger.error("Element is not clickable using locator: <{}>", element);
        }
    }

    public WebElement getDynamicElement(String locatorType, String value) {
        return getDynamicElement(locatorType, value, -1);
    }

    public WebElement getDynamicElement(String locatorType, String value, int instance) {
        String instanceIndex = instance >= 0 ? ".instance(" + instance + ")" : "";
        switch (locatorType.toLowerCase()) {
            case "id":
                return driver.get().findElement(AppiumBy.id(value));
            case "accessibility":
                return driver.get().findElement(AppiumBy.accessibilityId(value));
            case "xpath":
                return driver.get().findElement(By.xpath(value));
            case "text":
                return driver.get().findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"" + value + "\")" + instanceIndex));
            case "textcontains":
                return driver.get().findElement(AppiumBy.androidUIAutomator("new UiSelector().textContains(\"" + value + "\")" + instanceIndex));
            case "resourceid":
                return driver.get().findElement(AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"" + value + "\")" + instanceIndex));
            case "resourceidcontains":
                return driver.get().findElement(AppiumBy.androidUIAutomator("new UiSelector().resourceIdMatches(\".*" + value + ".*\")" + instanceIndex));
            case "description":
                return driver.get().findElement(AppiumBy.androidUIAutomator("new UiSelector().description(\"" + value + "\")" + instanceIndex));
            case "descriptioncontains":
                return driver.get().findElement(AppiumBy.androidUIAutomator("new UiSelector().descriptionContains(\"" + value + "\")" + instanceIndex));
            default:
                throw new IllegalArgumentException(
                        "Unsupported locator type: " + locatorType
                );
        }
    }

    public String getDateAfter(Integer dateAfter) {
        Date currentDate = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(currentDate);
        calendar.add(Calendar.DATE, dateAfter);
        return dateFormat.format(calendar.getTime());
    }

    public void sendKeysToElement(WebElement element, String textToSend) {
        try {
            waitUntilElementIsVisible(element);
            element.clear();
            element.sendKeys(textToSend);
            logger.info("Successfully Sent the following keys: '{}' to element: <{}>", textToSend, element);
        } catch (NoSuchElementException | TimeoutException e) {
            logger.error("Unable to sent the following keys: '{}' to element: <{}>", textToSend, element);
        }
    }

    public boolean isElementDisplayed(WebElement element) {
        try {
            return element.isDisplayed();
        } catch (NoSuchElementException | StaleElementReferenceException | TimeoutException e) {
            logger.error("Exception! while checking the visibility of element. Exception: {}", e.getMessage());
            return false;
        }
    }

    public void tapAtCoordinates(int x, int y) {
        driver.get().executeScript(
                "mobile: clickGesture",
                Map.of(
                        "x", x,
                        "y", y
                )
        );
    }

    public void swipe(int startX, int startY, int endX, int endY) {

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 0);

        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(600), PointerInput.Origin.viewport(), endX, endY));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.get().perform(Collections.singletonList(swipe));
    }

    public void swipeByPercentage(double startXPercent, double startYPercent, double endXPercent, double endYPercent) {

        Dimension size = driver.get().manage().window().getSize();

        int startX = (int) (size.getWidth() * startXPercent);
        int startY = (int) (size.getHeight() * startYPercent);
        int endX = (int) (size.getWidth() * endXPercent);
        int endY = (int) (size.getHeight() * endYPercent);

        swipe(startX, startY, endX, endY);
    }

    public void forLoopSwipe(WebElement element, double startXPercent, double startYPercent, double endXPercent, double endYPercent) {

        for (int i = 0; i < 15; i++) {
            try {
                if (element.isDisplayed()) {
                    logger.info("Element found after swiping");
                    break;
                }
            } catch (NoSuchElementException | StaleElementReferenceException e) {
                logger.info("Element not visible. Swiping...");
            }
            swipeByPercentage(startXPercent, startYPercent, endXPercent, endYPercent);
        }
    }

    public void forLoopSwipeDynamic(String locatorType, String value, double startXPercent, double startYPercent, double endXPercent, double endYPercent) {

        for (int i = 0; i < 15; i++) {
            try {
                if (getDynamicElement(locatorType, value).isDisplayed()) {
                    logger.info("element found after scrolling");
                    break;
                }
            } catch (NoSuchElementException | StaleElementReferenceException e) {
                logger.info("element not visible. Scrolling...");
            }
            swipeByPercentage(startXPercent,startYPercent,endXPercent, endYPercent);
        }
    }

}
