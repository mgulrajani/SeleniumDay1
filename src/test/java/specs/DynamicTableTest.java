package specs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class DynamicTableTest {
    public static void main(String[] args) {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("headless");
        WebDriver driver = new ChromeDriver(options);

        // 1. Go to dynamic table page
        driver.get("https://demoqa.com/webtables");

        // 2. WAIT for table to load (explicit waits)

        // Add this at the start of ANY headless test
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));

         wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"root\"]/div/div/div/div[2]/div[1]")));

        // 3. Get first row data (with explicit waits)
        String firstRow = driver.findElement(By.xpath("//*[@id=\"root\"]/div/div/div/div[2]/div[1]/div[2]/table/tbody/tr[1]")).getText();
        System.out.println("First row data: " + firstRow);

        // 4. Close browser
        driver.quit();
    }
}
