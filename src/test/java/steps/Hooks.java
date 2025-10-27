package steps;

import config.WebDriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.WebDriver;
import utils.ConfigReader;
import utils.DriverManager;
import utils.ScreenshotHelper;

public class Hooks {

    @Before
    public static void setUp() {
        String browser = ConfigReader.getBrowser();
        WebDriver driver = WebDriverFactory.createDriver(browser);
        DriverManager.setDriver(driver);
        IO.println("Driver initialized: " + driver.getClass().getSimpleName());
    }

    @After
    public static void tearDown(Scenario scenario) {
        WebDriver driver = DriverManager.getDriver();

        if (scenario.isFailed()) {
            ScreenshotHelper.takeScreenshot(
                    driver,
                    scenario.getName().replaceAll(" ", "_")
            );

            byte[] screenshot = ScreenshotHelper.takeScreenshotAsBase64(driver).getBytes();
            scenario.attach(screenshot, "image/png", scenario.getName());

            System.out.println("Test failed. Screenshot saved.");
        }

        DriverManager.quitDriver();
    }

    @After("@screenshot")
    public void takeScreenshotForTag(Scenario scenario) {
        WebDriver driver = DriverManager.getDriver();
        ScreenshotHelper.takeScreenshot(driver, scenario.getName());
    }
}
