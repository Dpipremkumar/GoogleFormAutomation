package demo;

import java.time.Instant;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.logging.Level;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import demo.wrappers.SeleniumUtil;

public class TestCases {
    SeleniumUtil selenium ;
    ChromeDriver driver;

    /*
     * TODO: Write your tests here with testng @Test annotation.
     * Follow `testCase01` `testCase02`... format or what is provided in
     * instructions
     */

    /*
     * Do not change the provided methods unless necessary, they will help in
     * automation and assessment
     */
    @BeforeTest
    public void startBrowser() {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
         // PASS DRIVER TO WRAPPERS
        selenium = new SeleniumUtil(driver);
    }
        @Test
    public void testCase01() throws InterruptedException {

        selenium.navigateTo(
                "https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform"
        );

        // Name field
        selenium.enterText("(//input[@type='text'])[1]", "Crio Learner");

        long epochTime = Instant.now().getEpochSecond();

        // Long answer field
        selenium.enterText("//textarea","I want to be the best QA Engineer! " + epochTime);

        // Experience
        // selenium.click("//span[text()='3 - 5']");
        selenium.validateAutomationTestingAllExpericenceRadiobutton("//span[@role='presentation']//span");
        // Skills
        selenium.click("//span[text()='Java']");
        selenium.click("//span[text()='Selenium']");
        selenium.click("//span[text()='TestNG']");

        // Dropdown
            selenium.selectDropdownOption("Mr");
            selenium.selectDropdownOption("Ms");
            selenium.selectDropdownOption("Mrs");
            selenium.selectDropdownOption("Dr");
            selenium.selectDropdownOption("Rather not say");
        
        // Date (7 days before today)
        LocalDate date = LocalDate.now().minusDays(7);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM-dd-yyyy");

        selenium.enterText("//input[@type='date']", date.format(formatter));

        // Time
        selenium.enterText("//input[@aria-label='Hour']", "07");
        selenium.enterText("//input[@aria-label='Minute']", "30");
            Thread.sleep(10000);
        // Submit
        selenium.click("//span[text()='Submit']");

        String text = selenium.getText("//div[@class='idZHHb']");
        System.out.println("Displayed : "+ text);
        Assert.assertTrue(text.contains("Thanks for your response"));
        Assert.assertTrue(text.contains("Submit another response"));
                    Thread.sleep(10000);
                    

    }


    @AfterTest
    public void endTest() {
        driver.close();
        driver.quit();

    }
}