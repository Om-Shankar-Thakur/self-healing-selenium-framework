package driver;

import org.openqa.selenium.*;
import utils.DOMUtils;
import healing.LocatorMetadata;
import healing.HealingServiceClient;

public class SelfHealingDriver {

    private WebDriver driver;

    public SelfHealingDriver(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement findElement(By by) {

        try {
            return driver.findElement(by);

        } catch (NoSuchElementException e) {

            System.out.println("⚠ Locator failed: " + by.toString());

            // ===== Extract metadata =====
            String pageUrl = driver.getCurrentUrl();

            String locatorFull = by.toString(); // Example: By.id: wrong-id
            String[] parts = locatorFull.split(":", 2);

            String locatorType = parts[0];
            String locatorValue = parts.length > 1 ? parts[1].trim() : "";

            LocatorMetadata metadata =
                    new LocatorMetadata(locatorType, locatorValue, pageUrl);

            System.out.println("Metadata: " + metadata);

            // ===== Capture DOM =====
            String dom = DOMUtils.getPageDOM(driver);
            System.out.println("DOM captured. Length: " + dom.length());

            // ===== Call AI Healing Service =====
            System.out.println("Calling AI healing service...");

            String newLocator =
                    HealingServiceClient.requestHealing(dom, locatorValue);

            if (newLocator != null && !newLocator.isEmpty()) {

                System.out.println("AI suggested locator: " + newLocator);

                try {
                    WebElement healedElement =
                            driver.findElement(By.tagName(newLocator));

                    System.out.println("✔ Self-healing successful using AI!");
                    return healedElement;

                } catch (Exception retryException) {

                    System.out.println("AI suggested locator failed on retry.");
                    throw e;
                }
            }

            System.out.println("AI healing failed. No alternative found.");
            throw e;
        }
    }

    public void get(String url) {
        driver.get(url);
    }

    public void quit() {
        driver.quit();
    }
}
