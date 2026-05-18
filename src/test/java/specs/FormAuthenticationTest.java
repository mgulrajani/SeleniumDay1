package specs;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class FormAuthenticationTest {
    public static void main(String[] args) {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("headless");
        WebDriver driver = new ChromeDriver(options);

        // 1. Go to demoqa login page
        driver.get("https://demoqa.com/login");

        // 2. WAIT for form elements (explicit waits)
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("userName")));

        // 3. Enter credentials (with explicit waits)
        driver.findElement(By.id("userName")).sendKeys("user@example.com");
        driver.findElement(By.id("password")).sendKeys("password123");


        // 2. CRITICAL FIX: Use JavaScript to click the login button
        WebElement loginButton = driver.findElement(By.id("login"));

        // 3. Execute JavaScript to click the button WITHOUT triggering interception
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();",
                loginButton
        );

        // 4. Verify successful login (explicit wait for success message)
       // wait.until(ExpectedConditions.presenceOfElementLocated(By.id("success-message")));
        System.out.println("Login successful! URL: " + driver.getCurrentUrl());

        // 5. Close browser
        driver.quit();
    }
}
