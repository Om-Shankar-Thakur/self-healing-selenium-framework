package tests;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import base.BaseTest;

public class HealingTest extends BaseTest {

    @Test
    public void testLocatorHealing() {

        driver.get("https://google.com");

        // intentionally wrong
        driver.findElement(By.id("wrong-id"));
    }
}
