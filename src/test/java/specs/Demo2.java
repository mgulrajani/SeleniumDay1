package specs;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Demo2 {
    public static void main(String[] args) {
        // Run on Firefox
        WebDriver driver = new FirefoxDriver();
        driver.get("https://www.google.com");
        driver.quit();

    }
}
