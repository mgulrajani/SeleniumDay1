package specs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


public class GoogleSearch {
        public static void main(String[] args) {
            // 1. Set up ChromeDriver (use your existing driver path)
            ChromeOptions options = new ChromeOptions();
            options.addArguments("headless"); // Runs in background (no browser window)
            WebDriver driver = new ChromeDriver(options);

            // 2. Visit Google
            driver.get("https://www.google.com");

            // 3. Search for "Selenium"

            // 4. Wait for result (critical for Java)

            // 2. Search for "Selenium" (with EXPLICIT WAIT)
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // 10s timeout

            // WAIT FOR SEARCH BOX TO BE PRESENT (no Thread.sleep!)
            wait.until(ExpectedConditions.presenceOfElementLocated(By.name("q")));


            WebElement searchBox = driver.findElement(By.name("q"));
            searchBox.sendKeys("Selenium");
            searchBox.submit();

            // 5. Print result
            System.out.println("Searched for: Selenium");
            System.out.println("URL: " + driver.getCurrentUrl());

            // 6. Close browser
            driver.quit();
        }
    }


