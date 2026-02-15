package utils;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class DOMUtils {

    public static String getPageDOM(WebDriver driver) {

        JavascriptExecutor js = (JavascriptExecutor) driver;
        return (String) js.executeScript(
                "return document.documentElement.outerHTML;");
    }
}
