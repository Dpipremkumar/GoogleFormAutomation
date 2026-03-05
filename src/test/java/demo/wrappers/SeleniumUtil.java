package demo.wrappers;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SeleniumUtil {
  
    WebDriver driver;
    WebDriverWait wait;

    public SeleniumUtil(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void click(String locator) {

        WebElement element = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath(locator))
        );

        element.click();
    }

    public void enterText(String locator, String text) {

        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath(locator))
        );

        element.sendKeys(text);
    }

    public String getText(String locator) {

        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath(locator))
        );

        return element.getText();
    }

    public boolean isElementDisplayed(String locator) {

        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath(locator))
        );

        return element.isDisplayed();
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public void navigateTo(String url) {
        driver.get(url);
    }
}