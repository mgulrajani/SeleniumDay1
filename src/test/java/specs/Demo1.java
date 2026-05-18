package specs;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo1 {

    public static void main(String[] args) {
        // Launch Chrome and open Google
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.google.com");
        driver.quit();

    }
}
