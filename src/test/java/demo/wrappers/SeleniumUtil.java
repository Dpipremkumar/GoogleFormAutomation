package demo.wrappers;

import java.time.Duration;
import java.util.List;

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
                ExpectedConditions.elementToBeClickable(By.xpath(locator)) );
        System.out.println("Click on this element : "+ element.getText());
        element.click();
    }

    public void enterText(String locator, String text) {

        WebElement element = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath(locator))
        );

        element.clear();
        System.out.println("Enter test data"+ text);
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

    public void validateAutomationTestingAllExpericenceRadiobutton(String xpathValue) {

        List<WebElement> lists = wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath(xpathValue))
        );

        for (WebElement list : lists) {

            wait.until(ExpectedConditions.elementToBeClickable(list)).click();

            System.out.println("Selected element : " + list.getText());
        }
    }

    public void selectDropdownOption(String optionText) throws InterruptedException {
        click("//div[@role='listbox']");

        String xpath = "//div[@role='option']//span[normalize-space()='" + optionText + "']";

        WebElement element = wait.until( ExpectedConditions.elementToBeClickable(By.xpath(xpath)));

        element.click();

        System.out.println("Selected dropdown option: " + optionText);
        Thread.sleep(1000);

    }
}