package base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    protected driver.SelfHealingDriver driver;

    @BeforeMethod
    public void setUp() {
        WebDriver original = DriverFactory.createDriver();
        driver = new driver.SelfHealingDriver(original);
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
